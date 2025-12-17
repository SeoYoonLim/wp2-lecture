package com.wp2.springdatajpatest.view;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class SingerSummary {
	
	private String firstName;
	private String lastName;
	private String latestAlbum;
	
}
