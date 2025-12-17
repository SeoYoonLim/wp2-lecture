package com.wp2.webboard.board.service;

public class BoardPagingParams {
	
	private int limit;
	private int offset;
	
	public BoardPagingParams(int limit, int offset) {
		this.limit = limit;
		this.offset = offset;
	}

	public int getLimit() {
		return limit;
	}
	
	public void setLimit(int limit) {
		this.limit = limit;
	}
	
	public int getOffset() {
		return offset;
	}
	
	public void setOffset(int offset) {
		this.offset = offset;
	}

}
