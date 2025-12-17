package com.wp2.webboard.board.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class BoardPagingParameter {

	private int limit;
	private int offset;
	
	public BoardPagingParameter(int limit, int offset) {
		this.limit = limit;
		this.offset = offset;
	}
	
	
}
