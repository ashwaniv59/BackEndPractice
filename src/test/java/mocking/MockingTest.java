package mocking;
import org.mockito.Mockito;

class PANCard{
	public  String isValid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true) {
			return "is valid PAN";
		}else {
			return "is invalid PAN";
		}
	}
	public static PANCard getMockObject() {
		PANCard mocObj=Mockito.mock(PANCard.class);
		Mockito.when(mocObj.isValid("ABCDE1234A")).thenReturn("Valid PAN Card");
		Mockito.when(mocObj.isValid("ABCDE1234B")).thenReturn("Valid PAN Card");
		Mockito.when(mocObj.isValid("ABCDE1234a")).thenReturn("Invalid PAN Card ");
		return mocObj;
	}
}
public class MockingTest {
	public static void main(String[] args) {
		PANCard obj = PANCard.getMockObject();
		System.out.println(obj.isValid("ABCDE1234A"));
		System.out.println(obj.isValid("ABCDE1234B"));
		System.out.println(obj.isValid("ABCDE1234a"));
	}
}
 