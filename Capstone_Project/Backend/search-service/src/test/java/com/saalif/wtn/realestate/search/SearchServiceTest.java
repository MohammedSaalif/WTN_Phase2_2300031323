package com.saalif.wtn.realestate.search;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
class SearchServiceTest {
    @Test void propertyEventMaterializesProjection(){
        SearchRepository repository=mock(SearchRepository.class);
        when(repository.findById(7L)).thenReturn(Optional.empty());
        new SearchService(repository).receive("""
          {"eventId":"event-7","kind":"PROPERTY_UPSERTED","recipients":[],"message":"",
           "data":{"id":7,"agentId":2,"title":"Two bedroom unit","description":"Synthetic test",
             "city":"Vijayawada","locality":"Benz Circle","address":"Sample lane","lat":16.5,"lng":80.6,"bhk":2,
             "type":"APARTMENT","purpose":"RENT","price":18000,"status":"AVAILABLE","images":[]}}
          """);
        verify(repository).save(argThat(p->p.id==7&&p.bhk==2&&p.city.equals("Vijayawada")&&p.status.equals("AVAILABLE")));
    }
    @Test void deleteEventRemovesProjection(){
        SearchRepository repository=mock(SearchRepository.class);
        new SearchService(repository).receive("""
          {"eventId":"event-delete","kind":"PROPERTY_DELETED","recipients":[],"message":"","data":{"id":7}}
          """);
        verify(repository).deleteById(7L);
    }
}
