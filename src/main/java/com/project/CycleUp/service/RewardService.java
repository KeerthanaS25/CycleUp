package com.project.CycleUp.service;

import com.project.CycleUp.dto.VoucherDTO;
import com.project.CycleUp.model.User;
import com.project.CycleUp.model.Voucher;
import com.project.CycleUp.repository.UserRepository;
import com.project.CycleUp.repository.VoucherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RewardService {

    private final UserRepository userRepository;
    private final VoucherRepository voucherRepository;

    public RewardService(UserRepository userRepository, VoucherRepository voucherRepository) {
        this.userRepository = userRepository;
        this.voucherRepository = voucherRepository;
    }

    public int getUserCoins(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return user.getWalletCoins();
    }

    public List<VoucherDTO> getVouchers() {
        return voucherRepository.findAll()
                .stream()
                .map(v -> new VoucherDTO(v.getId(), v.getName(), v.getDescription(), v.getCost()))
                .toList();
    }

    public boolean redeemVoucher(Long userId, Long voucherId) {
        User user = userRepository.findById(userId).orElseThrow();
        Voucher voucher = voucherRepository.findById(voucherId).orElseThrow();

        if (user.getWalletCoins() < voucher.getCost()) {
            return false;
        }


        user.setWalletCoins(user.getWalletCoins() - voucher.getCost());
        userRepository.save(user);


        voucherRepository.delete(voucher);

        return true;
    }

}
