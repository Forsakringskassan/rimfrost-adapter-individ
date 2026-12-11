package se.fk.rimfrost.adapter.individ.adapter;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import se.fk.github.jaxrsclientfactory.JaxrsClientFactory;
import se.fk.github.jaxrsclientfactory.JaxrsClientOptionsBuilders;
import se.fk.rimfrost.adapter.individ.model.Idtyp;
import se.fk.rimfrost.adapter.individ.model.Individ;
import se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.IndividControllerApi;

@SuppressWarnings("unused")
@ApplicationScoped
public class IndividAdapter
{
   @ConfigProperty(name = "individ.api.base-url")
   String individBaseUrl;

   @Inject
   IndividMapper mapper;

   private IndividControllerApi individClient;

   @PostConstruct
   void init()
   {
      this.individClient = new JaxrsClientFactory()
            .create(JaxrsClientOptionsBuilders.createClient(individBaseUrl, IndividControllerApi.class)
                  .build());
   }

   public Individ searchIndivid(Idtyp idtyp)
   {
      try
      {
         var apiResponse = individClient.searchIndivid(mapper.toApiIdtyp(idtyp));
         return mapper.toIndivid(apiResponse);
      }
      catch (WebApplicationException ex)
      {
         if (ex.getResponse().getStatus() == 404)
         {
            // return null instead of throwing when no individ matches
            return null;
         }
         throw ex; // rethrow other exceptions
      }
   }
}
