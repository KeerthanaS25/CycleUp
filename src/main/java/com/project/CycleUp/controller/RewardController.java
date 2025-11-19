package com.project.CycleUp.controller;

import com.project.CycleUp.dto.VoucherDTO;
import com.project.CycleUp.service.RewardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping("/rewards")
    public String rewardsPage(@RequestParam("userId") Long userId, Model model) {

        model.addAttribute("walletCoins", rewardService.getUserCoins(userId));


        List<VoucherDTO> vouchers = rewardService.getVouchers();
        model.addAttribute("vouchers", vouchers);


        model.addAttribute("userId", userId);

        return "rewards";
    }

    @PostMapping("/redeem-voucher")
    public String redeemVoucher(
            @RequestParam Long userId,
            @RequestParam Long voucherId,
            Model model) {

        boolean success = rewardService.redeemVoucher(userId, voucherId);


        model.addAttribute("redeemSuccess", success);

        return "redirect:/rewards?userId=" + userId;
    }

}
