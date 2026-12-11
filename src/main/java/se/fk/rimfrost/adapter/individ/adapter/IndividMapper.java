package se.fk.rimfrost.adapter.individ.adapter;

import jakarta.enterprise.context.ApplicationScoped;
import se.fk.rimfrost.adapter.individ.model.Idtyp;
import se.fk.rimfrost.adapter.individ.model.ImmutableIndivid;
import se.fk.rimfrost.adapter.individ.model.Individ;
import se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.model.SokIndividResponse;

@ApplicationScoped
public class IndividMapper
{
   public se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.model.Idtyp toApiIdtyp(Idtyp idtyp)
   {
      return new se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.model.Idtyp()
            .typId(idtyp.typId())
            .varde(idtyp.varde());
   }

   public Individ toIndivid(SokIndividResponse apiResponse)
   {
      if (apiResponse == null)
      {
         return null;
      }

      return ImmutableIndivid.builder()
            .id(apiResponse.getId())
            .build();
   }

}
