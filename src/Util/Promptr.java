package Util;

import CC.$.Q$Q.Point1$1;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import java.awt.Component;
import javax.swing.JOptionPane;

@Finishd(Is_Finishd=true)
public class Promptr
{
	@Finishd(Is_Finishd=true)
	public String MSg,Titl,StRt;
		@Finishd(Is_Finishd=true)
		public void Set(String MSg,
						String Titl,
						String StRt)
		{
			this.MSg =MSg;
			this.Titl=Titl;
			this.StRt=StRt;
		}

	@Finishd(Is_Finishd=true)
	public static String Prompt_String(Component Parnt,
		String MSg,String Titl,String StRt)
	{
		return (String)JOptionPane.showInputDialog(Parnt,
			MSg,Titl,
			JOptionPane.PLAIN_MESSAGE,
			null,
			null,
			StRt);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public String Prompt_String(Component Parnt,
									String StRt)
		{return Prompt_String(Parnt,MSg,Titl,StRt);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public String Prompt_String(Component Parnt)
			{return Prompt_String(Parnt,MSg,Titl,StRt);}

	@Finishd(Is_Finishd=true)
	public Promptr(String MSg,
				   String Titl,
				   String StRt)
	{Set(MSg,Titl,StRt);}

	public class Bound_Promptr implements Point1$1<String,String>
	{
		public Promptr Rapd;
		public Component Parnt;
			public String Prompt_String(String StRt)
			{return Rapd.Prompt_String(Parnt,StRt);}
			@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			public String Point1$1(String StRt)
			{return Prompt_String(StRt);}

		public Bound_Promptr(Promptr Rapd,Component Parnt)
		{
			this.Parnt=Parnt;
			this.Rapd=Rapd;
		}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public Point1$1<String,String> Bind_Com(Component Parnt)
	{return new Bound_Promptr(this,Parnt);}

	public static final Promptr
				 String_Promptr=new Promptr(
					 "Enter string:",
					 "String entry",""),
					NAm_Promptr=new Promptr(
						"Enter name:",
						"Name entry",""),
				 DisplA_Promptr=new Promptr(
					 "Enter text to display:",
				 	"Display entry","");
}