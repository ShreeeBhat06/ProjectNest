package com.projectnest.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.projectnest.model.Portfolio;

public interface PortfolioService {

    // ---------- Portfolio Management ----------
    String addPortfolio(Portfolio portfolio);

    List<Portfolio> ViewPortfolioByStudentId(int studentId);


    List<Portfolio> ViewAllPortfolios();

    Portfolio getPortfolioByStudentId(int studentId);

    String deletePortfolioById(int id);

    List<Portfolio> findByStudentId(int studentId);

    // add to PortfolioService interface
    Portfolio getPortfolioById(int id);

    String updatePortfolio(Portfolio portfolio, MultipartFile file) throws Exception;

    

}
