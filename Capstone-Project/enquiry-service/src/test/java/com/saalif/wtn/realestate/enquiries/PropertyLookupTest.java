package com.saalif.wtn.realestate.enquiries;
import org.junit.jupiter.api.Test;
import com.saalif.wtn.realestate.common.ApiException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class PropertyLookupTest {
    @Test void opensWhenDependencyFails(){
      PropertyClient client=mock(PropertyClient.class);
      when(client.detail(10L)).thenThrow(new IllegalStateException("service unavailable"));
      var lookup=new PropertyLookup(client);
      assertEquals("CLOSED",lookup.state());
      for(int i=0;i<2;i++)assertEquals(503,assertThrows(ApiException.class,()->lookup.available(10L)).status().value());
      assertEquals("OPEN",lookup.state());assertEquals(503,assertThrows(ApiException.class,()->lookup.available(10L)).status().value());
      verify(client,times(2)).detail(10L);
    }
}
