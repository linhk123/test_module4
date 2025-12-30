package com.test_modul4.controller;

import com.test_modul4.repository.ITypeRepository;
import com.test_modul4.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService productService;

    @Autowired
    private ITypeRepository typeRepo;

    @GetMapping("")
    public String list(Model model,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) Double price,
                       @RequestParam(required = false) Integer typeId,
                       @PageableDefault(size = 5) Pageable pageable) {

        model.addAttribute("productList", productService.findAll(name, price, typeId,pageable));
        model.addAttribute("types", typeRepo.findAll());

        // Giữ lại giá trị tìm kiếm trên form
        model.addAttribute("name", name);
        model.addAttribute("price", price);
        model.addAttribute("typeId", typeId);

        return "product/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam(value = "selectedIds", required = false) List<Integer> ids) {
        if (ids != null && !ids.isEmpty()) {
            productService.deleteIds(ids);
        }
        return "redirect:/product"; // Quay lại màn hình đã update
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        // 1. Gửi một đối tượng Product trống sang để binding với th:object="${product}"
        model.addAttribute("product", new com.test_modul4.entity.Product());

        // 2. Gửi danh sách loại sản phẩm để đổ vào dropdown select
        model.addAttribute("types", typeRepo.findAll());

        return "product/create"; // Đường dẫn tới file templates/product/create.html
    }
    @PostMapping("/create")
    public String saveProduct(@org.springframework.web.bind.annotation.ModelAttribute("product") com.test_modul4.entity.Product product) {
        // Gọi service để lưu vào Database
        productService.save(product);
        return "redirect:/product";
    }
}
