package com.bpi.training.lecture.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsInvarianceSolutionExample {
	
	public static void main (String[] args) {
		
		Box<ComicBook> comicBookBox = new Box<>();
        comicBookBox.setItem(new ComicBook("Marvel", "Stan Lee"));
        
        Box<TextBook> textbookBox = new Box<>();
        textbookBox.setItem(new TextBook("Science Book", "Ed"));
		
		List<Box<? extends Book>> bookBox = new ArrayList<>();
		bookBox.add(comicBookBox);
		bookBox.add(textbookBox);
				
		for (Box<? extends Book> box : bookBox) {
			Book book = box.getItem();
			System.out.println(book.toString());
		}
	
	}

} // End of GenericsInvarianceSolutionExample
