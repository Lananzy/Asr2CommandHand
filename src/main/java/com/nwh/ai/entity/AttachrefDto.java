package com.nwh.ai.entity;

import lombok.Data;

import java.util.Map;

@Data
public class AttachrefDto {
   public String input;

    public Map<Object, String> candidatesMap;
}
