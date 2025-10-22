public class Emp{
  protected String nom;
  // const
public void setinfosalaire(){

}
// constructeur:
public Emp(String nom){
  this.nom=nom;
}
public double getinfosalaire(){
  return 0;
}
public String getnom(){
  return nom;
}
}
// 2) employer_ordinaire
class emp_o extends Emp{
  private int nbrh;
  private double tarifh;
  public emp_o(String n){
    super(n);
  }
  public emp_o(String n,double tarifh, int nbrh ){
    super(n);
    this.tarifh=tarifh;
    this.nbrh=nbrh;
  }
  public setinfosalaire(int nb,double t){
    nbrh=nb;
    tarifh=t;
  }
public double getinfosalaire(){
  double salaire;
  if(nbrh<39){
    salaire=nbrh*tarifh;
  }else{
    salaire=(39*tarifh)+((nbrh-39)*tarifh*1.3);
  }
  return salaire;
}
}
class emp_r extends Emp{
  private int nbrh;
  private double tarifh;
  public emp_r(String n){
    super(n);
  }
  public emp_r(String n,double tarifh, int nbrh ){
    super(n);
    this.tarifh=tarifh;
    this.nbrh=nbrh;
  }
  public setinfosalaire(int nb,double t){
    nbrh=nb;
    tarifh=t;
  }
public double getinfosalaire(){
  double salaire;
  if(nbrh<39){
    salaire=nbrh*tarifh;
  }else{
    salaire=(39*tarifh)+((nbrh-39)*tarifh*1.5);
  }
  return salaire;
}

}
class emp_c extends Emp{
  private int sommef;
  private double chifre;
  public emp_c(String n){
    super(n);
  }
  public emp_c(String n,double chifre, int sommef ){
    super(n);
    this.sommef=sommef;
    this.chifre=chifre;
  }
  public setinfosalaire(int nb,double t){
    sommef=nb;
    chifre=t;
  }
public double getinfosalaire(){
  
  return sommef+chifre*0.1;
}
}
public class Paie {
    public static void main(String[] args) {
        // Tableau d'employés
        Emp[] employes = new Emp[5];

        // Création des employés
        employes[0] = new EmpO("Ali", 10.0, 40);         
        employes[1] = new EmpR("Sami", 12.0, 45);         
        employes[2] = new EmpC("Mohamed", 500.0, 2000.0); 
        employes[3] = new EmpC("Nour");                   
        employes[4] = new EmpO("Yassine");                

        
        ((EmpC) employes[3]).setInfosSalaire(400.0, 3000.0);
        ((EmpO) employes[4]).setInfosSalaire(42, 9.5);

        
        for (Emp e : employes) {
            System.out.println(e.getNom() + " gagne " + e.getInfosSalaire() + " D");
        }
    }
}

