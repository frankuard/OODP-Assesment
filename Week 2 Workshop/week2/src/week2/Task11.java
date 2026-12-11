package week2;

public class Task11 {

	public static void main(String[] args) {
		Book book = new Book();
		
		book.read();
		book.write();
		
	}
}

interface Readable{
	void read();
}


interface Writeable{
	void write();
}

class Book implements Readable, Writeable{
	
	@Override
	public void read(){
		System.out.println("Book is to be read");
	}
	
	@Override
	public void write(){
		System.out.println("Book cannot be overwritten");
	}
}