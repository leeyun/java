public class ArrayReferenceObjectExample {
	public static void main(String[] args) {
		String[] strArray= new String[3];
		strArray[0] = "Java";
		strArray[1] = "Java";// strArray[0]과strArray[1]의데이터가동일,메모리공유
		strArray[2] = new String("Java");
		
		System.out.println( strArray[0] == strArray[1] ); //true: 같은객체참조
		System.out.println( strArray[0] == strArray[2] ); //false: 다른객체를참조
		System.out.println( strArray[0].equals(strArray[2]) ); //true: 문자열의내용이동일
		
		System.out.printf("strArray[0] 주소: 0x%x\n", System.identityHashCode(strArray[0]));
		System.out.printf("strArray[1] 주소: 0x%x\n", System.identityHashCode(strArray[1]));
		System.out.printf("strArray[2] 주소: 0x%x\n", System.identityHashCode(strArray[2]));
	}
}
