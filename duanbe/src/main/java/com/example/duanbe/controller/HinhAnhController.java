package com.example.duanbe.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.duanbe.response.HinhAnhView;
import com.example.duanbe.service.HinhAnhService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/admin/quan_ly_san_pham")
public class HinhAnhController {
    @Autowired
    HinhAnhService hinhAnhService;
    @GetMapping("/HinhAnhSanPham")
    public List<HinhAnhView> listHATheoCTSP(@RequestParam(name = "idCTSP") Integer id,
                                            @RequestParam(name = "anhChinh", required = false) Boolean anhChinh){
        return hinhAnhService.listAnhTheoCTSP(id,anhChinh);
    }
}
