package se.fk.rimfrost.adapter.individ.adapter;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.quarkus.test.component.QuarkusComponentTest;
import java.util.UUID;

import jakarta.ws.rs.WebApplicationException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.rimfrost.adapter.individ.model.Idtyp;
import se.fk.rimfrost.adapter.individ.model.ImmutableIdtyp;
import se.fk.rimfrost.adapter.individ.model.ImmutableIndivid;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@QuarkusComponentTest(value =
{
      IndividMapper.class
})
public class IndividAdapterTest
{
   private static final UUID PNR_TYP_ID = UUID.fromString("4c34906c-03d9-425f-9a1a-062ef6eb88c7");

   private static WireMockServer server;

   @BeforeAll
   public static void setup()
   {
      server = new WireMockServer(
            options()
                  .dynamicPort()
                  .usingFilesUnderDirectory("src/test/resources"));
      server.start();

      System.setProperty("individ.api.base-url", server.baseUrl());
   }

   @AfterAll
   public static void teardown()
   {
      if (server != null)
      {
         server.stop();
      }
   }

   private static Idtyp idtyp(String varde)
   {
      return ImmutableIdtyp.builder()
            .typId(PNR_TYP_ID)
            .varde(varde)
            .build();
   }

   @Test
   void testSearchIndivid200(IndividAdapter individAdapter)
   {
      var expectedResponse = ImmutableIndivid.builder()
            .id(UUID.fromString("ed7a3aba-7ba7-4639-b92f-87a8bb26989b"))
            .build();

      var response = individAdapter.searchIndivid(idtyp("19990101-9999"));
      assertEquals(expectedResponse, response);
   }

   @Test
   void testSearchIndivid404(IndividAdapter individAdapter)
   {
      var response = individAdapter.searchIndivid(idtyp("19990101-0000"));
      assertNull(response);
   }

   @Test
   void testSearchIndivid500(IndividAdapter individAdapter)
   {
      assertThrows(WebApplicationException.class,
            () -> individAdapter.searchIndivid(idtyp("19990101-5555")));
   }
}
