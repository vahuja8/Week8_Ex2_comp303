package com.va.week8;

import java.util.HashSet;

/*
 * created for achieving abstraction of data.  -- so that methods can run in isolated.. 
 * not affected by others.. 
 */

public interface BookService {
	
	/*
	 * create methods for operationss
	 */
	HashSet<Book> finadallBook();
	Book findBookById(long id);
	void addBook(Book b);
	void deleteAllData();
	

}
