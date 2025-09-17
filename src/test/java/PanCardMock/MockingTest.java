package PanCardMock;

import org.mockito.Mockito;

class PANCard{
	public  String isvalid(String pancard) {
		if(pancard.matches("[A_Z]{5}[0-9]{4}[A-Z]")==true) {
			return "is valid pan";
	}else {
		return "is invalid pancard";
	}
  }
	public static PANCard getMockObject() {
		PANCard mocObj = Mockito.mock(PANCard.class);
		Mockito.when(mocObj.isvalid("ABCDR1234A")).thenReturn("valid PAN card");
		Mockito.when(mocObj.isvalid("ABCDR1234P")).thenReturn("valid PAN card");
		Mockito.when(mocObj.isvalid("ABCDR1234A0")).thenReturn("invalid PAN card");
		
		return mocObj;
	}
}

public class MockingTest {
	public static void main(String[] args) {
		//System.out.println(PANCard.isvalid("ABCDE1234H"));
	  PANCard obj =	PANCard.getMockObject();
	  System.out.println(obj.isvalid("ABCDR1234P"));
	}

}
