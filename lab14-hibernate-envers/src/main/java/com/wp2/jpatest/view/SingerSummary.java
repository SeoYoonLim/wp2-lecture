package com.wp2.jpatest.view;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class SingerSummary {

	private String firstName;
	private String lastName;
	private String latestAlbum;
	
}
