package com.naren.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ErrorObject {

	private Integer statusCode;

	private String message;

	private Date timestamp;

    private List<String> details;

}
