package com.saalif.wtn.realestate.notifications;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
class NotificationServiceTest {
    private static final String EVENT="""
       {"eventId":"confirmation-7","kind":"VISIT_CONFIRMED","recipients":[3],
        "message":"Site visit #7 confirmed","data":{"id":7}}
       """;
    @Test void actualJsonEventCreatesRecipientNotification(){
        var repository=mock(NotificationRepository.class);
        new NotificationService(repository).receive(EVENT);
        verify(repository).save(argThat(n->n.userId==3&&n.message.equals("Site visit #7 confirmed")&&!n.read));
    }
    @Test void repeatedEventDoesNotCreateDuplicate(){
        var repository=mock(NotificationRepository.class);
        when(repository.existsByEventIdAndUserId("confirmation-7",3L)).thenReturn(true);
        new NotificationService(repository).receive(EVENT);
        verify(repository,never()).save(any(Notification.class));
    }
}
