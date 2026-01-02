
import org.springframework.context.support.ClassPathXmlApplicationContext;

import autoWiring.Company;
// autowiring cha code jar run kara y cha asla tar hya class ch pakage import kara y ch  scope ch jar asl tar he
//import autoWiring.Employee;
import beanScope.Employee;


public class ClientApplication {

	public static void main(String[] args) {

		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("demo.xml");
//		he je aahe te class madhe bean madhun internally value set hotat ya la ch setter injection mhantat

//		EmployeeSetterInjection e1 = (EmployeeSetterInjection)context.getBean("e");
//		e1.show();

// 		this is default constructor injection
//		EmpConstructorInjection consRef = (EmpConstructorInjection)context.getBean("constructorRef");
		
// 		this is parameterize constructor calling 
	//	EmpParameteriseConstructorInjection paraC = (EmpParameteriseConstructorInjection)context.getBean("paraCon");
		
		// this is for collection dependency 
//		CollectionDependency collRef = (CollectionDependency)context.getBean("collRef");
//		collRef.showNames();
	
		
		// MAP Dependency 
//		MapDependency mapRef = (MapDependency)context.getBean("mapRef");
//		mapRef.showMapsData();
	
//		object dependency -> means one class object is dependent on another class object 
//		we do this using set method , constructor injection , or direct by creating object in 
//		target class -> but direct in target class is a tight coupling it is not suitable here 
//		CompanyObjectDependencyTargetClass targetRefCA = (CompanyObjectDependencyTargetClass)context.getBean("targetRef");
//		targetRefCA.showObjectDepenData();
		
//		auto-Wiring
		
//		Company c = (Company)context.getBean("c");
//		c.showEmpData();
		
/*		Bean Scopes 1.singleton -> mhanje eka bean cha ek ch object create hoto he object he 
 * 		je spring ch container ye tya var ti depend astat each container la new object creation
 * 		but mostly we use only one container in a whole application i.e. 
 * 		ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext() cha use 
 * 		karto. ya t la single ton scope mhanje by default single ton asto bean madhe 
 * 		scope="singleton" as  
 * 
 *      2. prototype	-> jar prototype cha use kela tar jevdhya veles aapn ".getBean("e1")" 
 *      	la call karu memeory madhe tevdhe object create hotat. 
 *      	scope="prototype" as kara y ch bean madhe.
 *      
 *      prototype create an new object every time when we call getBean() means it create an 
 *      object when user request to  container every time 
*/
		
		Employee emp1 = (Employee)context.getBean("e1");
		System.out.println("HashCode of emp1 : "+System.identityHashCode(emp1));
		
		Employee emp2 = (Employee)context.getBean("e1");
		System.out.println("HashCode of emp1 : "+System.identityHashCode(emp2));
		
		Employee emp3 = (Employee)context.getBean("e1");
		System.out.println("HashCode of emp1 : "+System.identityHashCode(emp3));
		
		/*
		 * Eadger loading means when we create an Spring container and load an xml file then
		 * all bean objects are created and loaded at once all single ton beans are eadger 
		 * loaded .
		 * 
		 * BUT if we want to load only one object / bean at time once as per requirement then 
		 * we can use scope="prototype" means jevha aapn getBean("ref") la call karu and tyat 
		 * jya bean cha reference pass karu to ch object call hoto
		 * 
		 * But by default he singleton ast and eadger loaded i.e. at time xml loading all 
		 * objects created and loaded at onces mange te use hou or na hou te create and
		 * load hotat ch called as Eadger loading and Prototype cha jar use kela tar 
		 * Lazy loading 
		 * 
		 * lazy-init ="true" -> jari set kel tari each getBean la single object create and call
		 * hoto 
		 * 
		 * <bean> Attributes --------------------------------------------->   
		 * id [objecct cha ref], 
		 * class [class which we want to create object],
		 * scope [singleton,prototype], 
		 * autowired [1.byType 2. byName 3. byConstructor (constructor) 4. auto-detect],
		 * lazy-init ="true" [he kashya sathi we get single object at each getBean() call]  
		 *  
		 * */
		
		
	}

}
