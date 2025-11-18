package com.example.zhihu.ui.fragment.settings;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.zhihu.adapter.AccountsAdapter;
import com.example.zhihu.databinding.FragmentAccountManagementBinding;
import com.example.zhihu.model.Account;
import com.example.zhihu.ui.activity.LoginActivity;
import com.example.zhihu.database.DatabaseHelper;
import com.example.zhihu.util.SessionManager;

import java.util.List;

public class AccountManagementFragment extends Fragment implements AccountsAdapter.OnAccountClickListener {

    private FragmentAccountManagementBinding binding;
    private SessionManager sessionManager;
    private DatabaseHelper dbHelper;
    private AccountsAdapter accountsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAccountManagementBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        sessionManager = new SessionManager(requireContext());
        dbHelper = new DatabaseHelper(requireContext());
        
        setupViews();
        setupRecyclerView();
        loadCurrentAccount();
        loadAllAccounts();
    }

    private void setupRecyclerView() {
        binding.accountsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
    }

    private void setupViews() {
        // 删除账号按钮
        binding.btnDeleteAccount.setOnClickListener(v -> showDeleteAccountDialog());
        
        // 添加新账号按钮
        binding.btnAddAccount.setOnClickListener(v -> addNewAccount());
    }

    private void loadCurrentAccount() {
        if (sessionManager.isLoggedIn()) {
            String account = sessionManager.getUsername();
            binding.tvCurrentAccount.setText("当前账号: " + account);
        } else {
            binding.tvCurrentAccount.setText("未登录");
        }
    }

    private void loadAllAccounts() {
        String currentUsername = sessionManager.isLoggedIn() ? sessionManager.getUsername() : "";
        List<Account> accounts = dbHelper.getAllAccounts(currentUsername);
        
        accountsAdapter = new AccountsAdapter(accounts, this);
        binding.accountsRecyclerView.setAdapter(accountsAdapter);
    }

    @Override
    public void onAccountClick(Account account) {
        if (!account.isCurrent()) {
            // 切换账号
            showSwitchAccountDialog(account);
        }
    }

    private void showSwitchAccountDialog(Account account) {
        new AlertDialog.Builder(requireContext())
                .setTitle("切换账号")
                .setMessage("确定要切换到账号 \"" + account.getUsername() + "\" 吗？")
                .setPositiveButton("确定", (dialog, which) -> switchAccount(account))
                .setNegativeButton("取消", null)
                .show();
    }

    private void switchAccount(Account account) {
        // 更新 Session 为新账号
        sessionManager.createLoginSession(account.getUsername(), account.getEmail());
        
        Toast.makeText(requireContext(), "已切换到账号: " + account.getUsername(), Toast.LENGTH_SHORT).show();
        
        // 刷新界面
        loadCurrentAccount();
        loadAllAccounts();
        
        // 关闭当前页面，返回主界面
        requireActivity().finish();
    }

    private void showDeleteAccountDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("删除账号")
                .setMessage("确定要删除当前账号吗？此操作不可恢复！")
                .setPositiveButton("确定", (dialog, which) -> deleteAccount())
                .setNegativeButton("取消", null)
                .show();
    }

    private void deleteAccount() {
        if (!sessionManager.isLoggedIn()) {
            Toast.makeText(requireContext(), "请先登录", Toast.LENGTH_SHORT).show();
            return;
        }

        String account = sessionManager.getUsername();
        boolean deleted = dbHelper.deleteAccount(account);

        if (deleted) {
            Toast.makeText(requireContext(), "账号已删除", Toast.LENGTH_SHORT).show();
            sessionManager.logout();
            
            // 跳转到登录页面
            Intent intent = new Intent(requireContext(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            requireActivity().finish();
        } else {
            Toast.makeText(requireContext(), "删除失败", Toast.LENGTH_SHORT).show();
        }
    }

    private void addNewAccount() {
        // 跳转到注册页面
        Intent intent = new Intent(requireContext(), LoginActivity.class);
        startActivity(intent);
    }

    @Override
    public void onResume() {
        super.onResume();
        // 当从登录页面返回时刷新账号列表
        loadCurrentAccount();
        loadAllAccounts();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
