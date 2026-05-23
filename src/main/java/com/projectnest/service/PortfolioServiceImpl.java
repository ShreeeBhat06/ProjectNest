package com.projectnest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.projectnest.model.Portfolio;
import com.projectnest.repository.PortfolioRepository;

@Service
public class PortfolioServiceImpl implements PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Override
    public String addPortfolio(Portfolio portfolio) {
        List<Portfolio> existing = portfolioRepository.findByStudentId(portfolio.getStudent().getId());
    if (!existing.isEmpty()) {
        return "Portfolio already exists. You can edit the existing one.";
    }

    portfolioRepository.save(portfolio);
    return "Portfolio uploaded successfully";
}

    @Override
    public List<Portfolio> findByStudentId(int studentId) {
        return portfolioRepository.findByStudentId(studentId);
    }


    @Override
    public Portfolio getPortfolioById(int id) {
        return portfolioRepository.findById(id).orElse(null);
    }

    @Override
    public List<Portfolio> ViewAllPortfolios() {
    return portfolioRepository.findAll();
}

@Override
public Portfolio getPortfolioByStudentId(int studentId) {
    List<Portfolio> list = portfolioRepository.findByStudentId(studentId);
    return list.isEmpty() ? null : list.get(0); // Only return one
}

 public String deletePortfolioById(int id) {
        portfolioRepository.deleteById(id);
        return "Portfolio deleted successfully";
    }

 @Override
public List<Portfolio> ViewPortfolioByStudentId(int studentId) {
    return portfolioRepository.findByStudentId(studentId);
}
   @Override
    public String updatePortfolio(Portfolio portfolio, MultipartFile file) throws Exception {
        Optional<Portfolio> opt = portfolioRepository.findById(portfolio.getId());
        if (!opt.isPresent()) {
            return "Portfolio not found";
        }

        Portfolio existing = opt.get();
        // update fields
        existing.setRole(portfolio.getRole());
        existing.setSkills(portfolio.getSkills());
        // if a new file was uploaded, replace it
        if (file != null && !file.isEmpty()) {
            byte[] bytes = file.getBytes();
            javax.sql.rowset.serial.SerialBlob blob = new javax.sql.rowset.serial.SerialBlob(bytes);
            existing.setFile(blob);
        }
        portfolioRepository.save(existing);
        return "Portfolio updated successfully";
    }
}
