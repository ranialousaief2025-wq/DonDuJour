
package view;

import model.*;
import service.*;

final class Contexte {

 static final AuthService auth = new AuthService();
 static final DonService dons = new DonService();
 static final CollecteService collectes = new CollecteService();

 static int utilisateurId = 4, donId = 1;

 static {
  try {
   auth.inscrire(new Administrateur(
           1, "Admin", "admin@demo.test", "admin123"
   ));

   auth.inscrire(new Donateur(
           2, "Donateur demo", "donateur@demo.test",
           "demo123", "Tunis"
   ));

   auth.inscrire(new Beneficiaire(
           3, "Association demo", "beneficiaire@demo.test",
           "demo123", TypeBeneficiaire.association
   ));

  } catch (Exception e) {
   throw new IllegalStateException(e);
  }
 }

 static Donateur donateur() {
  return (Donateur) auth.getUtilisateurConnecte();
 }

 static Beneficiaire beneficiaire() {
  return (Beneficiaire) auth.getUtilisateurConnecte();
 }
}
