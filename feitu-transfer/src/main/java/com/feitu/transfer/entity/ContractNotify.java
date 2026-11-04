package com.feitu.transfer.entity;

import com.google.gson.Gson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractNotify {
    private String identity;
    private String name;
    private String contractNotify;
    private String addTime;
    private String bankAccountNo;
    private String alipayAccountNo;
}
