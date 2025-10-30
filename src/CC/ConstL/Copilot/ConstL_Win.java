package CC.ConstL.Copilot;

import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$Q.Point1$1;
import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.Truthy;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.QOt;
import static CC.Math.Bool.CalculAt_ScAl;
import static CC.Math.Bool.CalculAt_Unit;
import static CC.Encycloped.Abs.Scal.Gom.LOc_Havr.Unmov;
import static CC.Encycloped.Abs.Scal.Gom.Orbit.Orbit_Angl;
import static CC.Encycloped.Abs.Scal.Gom.Orbit.Orbit_Crcumfrnc;
import static CC.ConstL.XplOrr.Material_XplOrr;
import static Util.Edit_Util.UnsAvd_Edit;
import static Util.Gom_Util.CalculAt_RotAtd_Axes;
import static CC.ConstL.Copilot.ConstL_REdItr_Norml.Dfalt_Graph_REdItr;
import static Util.Promptr.String_Promptr;
import static Util.Promptr.NAm_Promptr;
import static Util.UI_Util.Ad_Butng;
import static CC.ConstL.FIl_Util.ShO_FIl_Dialog;
import static java.awt.BorderLayout.SOUTH;
import static java.awt.Color.*;
import static java.awt.FileDialog.LOAD;
import static java.awt.event.KeyEvent.*;
import CC.ConstL.Conectn_Typ;
import CC.ConstL.ConstLAtn;
import CC.ConstL.NOd_Typ;
import CC.ConstL.SOrc.Java.Java_PRsr;
import CC.ConstL.SimpleHtmlParser;
import CC.Encycloped.TIm.UpdAtbl;
import CC.Encycloped.Abs.Scal.Gom.*;
import Util.Colr_Pikr;
import Util.PlAn_Or_Rol_ROtAtbl;
import Util.Promptr;
import static java.lang.Math.toRadians;

import static java.lang.System.out;

public class ConstL_Win extends JFrame
  implements Gom_ConstL_Editr,RL_LOc_Havr,PlAn_Or_Rol_ROtAtbl
{
	//<editor-fold desc="Gom">
	@Finishd(Is_Finishd=true)
	private RL_LOc_Havr Parnt;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final RL_LOc_Havr Get_Gom_PArnt()
		{return Parnt;}
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public		 void Set_Gom_PArnt(RL_LOc_Havr PArnt)
		{this.Parnt=PArnt;}
	@Finishd(Is_Finishd=true)
	private LOc RL_LOc=new LOc(100,100,100);
		@Override @Neds_Ovrid(NEds=No ) @Finishd(Is_Finishd=true)
		public final LOc  Get_RL_LOc()
		{return RL_LOc;}
		@Override @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		public		 void Set_RL_LOc(LOc LOc)
		{RL_LOc=LOc;}
	//</editor-fold>

	//< editor-fold desc="Cam">
	public Cam Cam=new Cam(Dfalt_POV);
		public static double[] Dfalt_POV=new double[]{0,0,-20};
		public void TLeport_$Dfalt()
		{Cam.POV.Set_LOc(Dfalt_POV);}
		public double SpEd=.3;
	@Finishd(Is_Finishd=true)
	private LOc ROt=new LOc();//radians
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public	LOc Get_ROt()
		{return ROt;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_ROt(LOc ROt)
		{  this.ROt=ROt;}
		public double ROt_SpEd=.02;
	public final Hyp_Vectr Up=new Hyp_Vectr(),
						  For=new Hyp_Vectr(),
						  RIt=new Hyp_Vectr();
	public final LOc In_Vectr=new LOc();
	public double FOV=toRadians(60);
	public double NEr=.1,
				   FR=1000;
	public double TLeport_RL=10;
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void TLeport_$NOd()
	{
		String NAm=NAm_Promptr.Prompt_String(this);
		   NOd  To=(Truthy(NAm)				   )?Gar_NOd(NAm):
				(Get_NOd_A() instanceof NOd NOd)?	 NOd	 :
												 null		 ;
		if(To!=null)
		{
			double[] Old=Cam.POV.Get_LOc_CoP_As_ArA();

			Cam.POV.Set_LOc	(To	.Get_LOc_CoP_As_ArA());
			Cam.POV.Mov_SlId(For.$ArA(),TLeport_RL	 );

			out.println("Teleported "+QOt(Arrays.toString(Old						  ))+"→\n"+
									  QOt(Arrays.toString(Cam.POV.Get_LOc_CoP_As_ArA()))+"→\n"+
									  QOt(To)+'.');
		}
		else
		{
			out.println("Invalid teleportation destination: "+To);
		}
	}
	//</editor-fold>

	@Finishd(Is_Finishd=true)
	private List<String> DpNdNCg=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final List<String> Get_DpNdNCg()
		{	return DpNdNCg;   }
	@Finishd(Is_Finishd=true)
	private Map<String,Boolean> Is_DpNdNC_LOdd_Flagg=new HashMap<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Map<String,Boolean> Get_Is_DpNdNC_LOdd_Flagg()
		{	return Is_DpNdNC_LOdd_Flagg;   }

	@Finishd(Is_Finishd=true)
	private Map<String,NOd> NOdg=new HashMap<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Map<String,NOd> Get_NOdg()
		{return NOdg;}
	@Finishd(Is_Finishd=true)
	private List<Conectn> Conectng=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final List<Conectn> Get_Conectng()
		{return Conectng;}

	//<editor-fold desc="SL">
	@Finishd(Is_Finishd=true)
	private NOd SLectd_A=null,
				SLectd_B=null;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final NOd Get_NOd_A()
		{return SLectd_A;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_NOd_A(NOd NOd)
		{SLectd_A=NOd;}
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final NOd Get_NOd_B()
		{return SLectd_B;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_NOd_B(NOd NOd)
		{SLectd_B=NOd;}
	@Finishd(Is_Finishd=true)
	private Conectn Conectn_A,
					Conectn_B;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Conectn Get_Conectn_A()
		{return	  Conectn_A;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public			void Set_Conectn_A(Conectn Conectn)
		{Conectn_A=Conectn;}
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Conectn Get_Conectn_B()
		{return	  Conectn_B;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public			void Set_Conectn_B(Conectn Conectn)
		{Conectn_B=Conectn;}
	@Finishd(Is_Finishd=true)
	public Color SL_A_Colr=red ,
				 SL_B_Colr=blue,
				SL_AB_Colr=magenta,
				 Hovr_Colr=yellow;
	@Finishd(Is_Finishd=true)
	private boolean Do_SL_New_Object=true;
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public boolean Do_SL_New_Object()
		{return Do_SL_New_Object;}
	//</editor-fold>
	@Finishd(Is_Finishd=true)
	public JTextField
			NOd_Typ_Ntry=new JTextField(20),
		Conectn_Typ_Ntry=new JTextField(20);
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public NOd_Typ Get_NOd_Typ()
	{return		NOd_Typ.Gar_Typ(	NOd_Typ_Ntry.getText());}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public Conectn_Typ Get_Conectn_Typ()
	{return Conectn_Typ.Gar_Typ(Conectn_Typ_Ntry.getText());}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void Absorb_Typ()
	{
		if(Get_NOd_A() instanceof NOd SOrc)
		{Conectn_Typ_Ntry.setText(SOrc.Get_Typ().Get_NAm());}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public String Dfalt_String_SOrc(String StRt)
	{return String_Promptr.Prompt_String(this,StRt);}

	public Point Last_Mous=new Point();
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Point  Get_Mous_Point()
		{return Last_Mous;}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void UpdAt_Mous_Point(Point Point)
		{Last_Mous=Point;}
	public Drag_RsOrc Drag_RsOrc=new Drag_RsOrc();
	public Canvas_3D Canvas;

	//<editor-fold desc="MAk">
	public void MAk_NOd()
	{
		Reg_NOd(this,null,
		NAm_Promptr.Prompt_String(this),Get_NOd_Typ(),Cam.POV.Get_LOc_CoP_As_ArA());
	}
	public void MAk_Conectn()
	{
		Conect_AB();
	}

	public void Set_Only_Conectn()
	{
		 Disconect ();
		MAk_Conectn();
	}

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public NOd CoP_NOd()
	{
		return (Get_NOd_A() instanceof NOd Old)?
			CoP_NOd(Old,
				this::Dfalt_String_SOrc,
				this::Dfalt_String_SOrc):
			null;
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public NOd XtNd_LIn()
	{	return XtNd_Child(this::Dfalt_String_SOrc);   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public NOd Split()
	{	return Split(this::Dfalt_String_SOrc);   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public NOd Split_Branch()
	{	return Split_Branch(this::Dfalt_String_SOrc);   }
	//</editor-fold>

	//<editor-fold desc="Step">
	@Finishd(Is_Finishd=false)
	private List<Object> Stepg=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
		public List<Object> Get_Stepg()
		{return Stepg;}
		private boolean Is_UnsAvd=false;
			public boolean Get_Is_UnsAvd()
			{
				return Is_UnsAvd;
			}
			public	  void Set_Is_UnsAvd(boolean Is)
			{
				Is_UnsAvd=Is;
				UpdAt_Titl();
			}
	//</editor-fold>

	//<editor-fold desc="UI">
	public Set<Integer> KEg;
	public void Focus_Port()
	{
		Canvas.requestFocusInWindow();
		KEg.clear();
//		SwingUtilities.invokeLater(()->
//		{
//			Canvas.requestFocusInWindow();
//
//			new Timer(50, (EvNt)->
//			{
//				KEg.clear();
//				((Timer)EvNt.getSource()).stop();
//			}).start();
//		});
	}
	//</editor-fold>

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public Color Get_Bakground()
	{return black;}

	@Finishd(Is_Finishd=true)
	private Color Colr;
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Pik_Colr()
		{	Colr=Colr_Pikr.Pik_Colr(this,Colr,"Color picker");   }

	//<editor-fold desc="Graph">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void UpdAt_Titl()
	{
		setTitle("Constellatory"+((Get_Is_UnsAvd())?UnsAvd_Edit:
													"")+
				 ": "+URL);
	}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public void Stringfy_Graph(StringBuilder Bildr)
	{Dfalt_Graph_REdItr.Stringfy_Graph(this,Bildr);}

	@Finishd(Is_Finishd=true)
	private String URL="C:\\Users\\Consc\\IdeaProjects\\Copilot_Graph\\Modul_TrE.grf";
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public String Get_FIl()
		{
			return URL;
		}
		@Override @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		public void Set_FIl(String URL)
		{
			this.URL=URL;
			UpdAt_Titl();
		}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public void SAv_Graph(String URL)
	{
		Dfalt_Graph_REdItr.SAv_Graph(this,URL);
		Set_Is_UnsAvd(false);
		Focus_Port();
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public void Prompt_SAv_ConstL()
		{
	//		JFileChooser fc=new JFileChooser();
	//		if(fc.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION)return;
	//		File f=fc.getSelectedFile();
			SAv_Graph(ShO_FIl_Dialog(this,"Save Graph As",FileDialog.SAVE,".grf"));
		}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void Ad_ConstL(String URL)
	{
		out.println("Began adding constell...");

		Dfalt_Graph_REdItr.LOd_Graph(this,URL);
		Canvas.repaint();
		Focus_Port();

		out.println( "Done adding constell."  );
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Prompt_LOd_ConstL()
		{
//			JFileChooser fc=new JFileChooser();
//			if(fc.showOpenDialog(this)!=JFileChooser.APPROVE_OPTION)return;
//			File f=fc.getSelectedFile();
			String        URL=ShO_FIl_Dialog(this,"Open Graph",LOAD,".grf");
			if(Truthy(    URL))
			{
				LOd_Graph(URL);
				Set_FIl  (URL);
			}
		}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public boolean MAntAn_SL_Thru_LOd()
	{	return true;   }
	//</editor-fold>

	@Finishd(Is_Finishd=true)
	private List<UpdAtbl> UpdAt_Lisnrg=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public List<UpdAtbl> Get_UpdAt_Lisnrg()
		{return UpdAt_Lisnrg;}

	public void Aftr_Actn()
	{
		Focus_Port();
		repaint   ();
	}
	public ActionListener C(ActionListener Lisnr)
	{
		return (EvNt)->
		{
			try
			{
				Lisnr.actionPerformed(EvNt);
				Aftr_Actn();
			}
			catch(Exception X)
			{
				Aftr_Actn();

				throw X;
			}
		};
	}
		public ActionListener C(Runnable Actn)
		{
			return C((EvNt)->
				   {   Actn.run();   });
		}
	public double SlId_ScAl=1.01;
	public double SlId_ScAl_By=2;
	public void Tik()
	{
		if(!Canvas.isFocusOwner())
		{
			KEg.clear();

			return;
		}
		LOc ROt=Get_ROt();
		CalculAt_RotAtd_Axes(Up					 ,For				   ,RIt					  ,
							ROt.Get_COrd(0),ROt.Get_COrd(1),ROt.Get_COrd(2));
		Hyp_Vectr Up,RIt,For;
			if(!KEg.contains(VK_CONTROL))
			{
				 Up=this.Up ;
				For=this.For;
				RIt=this.RIt;
			}
			else
			{
				 Up=new Hyp_Vectr(0,1,0);
				For=new Hyp_Vectr(0,0,1);
				RIt=new Hyp_Vectr(1,0,0);
			}
		boolean Shift=KEg.contains(VK_SHIFT);
		NOd NOd=Get_NOd_A();
		try
		{
			In_Vectr.Snap_$Origin();
			In_Vectr.Mov(RIt.$ArA(),KEg.contains(VK_G	),KEg.contains(VK_D	  ),
						  Up.$ArA(),KEg.contains(VK_SPACE),KEg.contains(VK_B  ),
						 For.$ArA(),KEg.contains(VK_R	),KEg.contains(VK_F	  ));
			((Shift&&
			  NOd!=null)?NOd:
					 Cam.POV).Mov(In_Vectr);
			if(NOd!=null&&KEg.contains(VK_ALT))
			{	LOc_Havr.Unmov(NOd.Get_Childrn(),In_Vectr);   }
			/*ROt*/
			if(Shift)
			{
				double X=CalculAt_Unit(ROt_SpEd  ,KEg.contains(VK_RIGHT),KEg.contains(VK_LEFT)),
					   Y=CalculAt_Unit(ROt_SpEd  ,KEg.contains(VK_DOWN ),KEg.contains(VK_UP  )),
					   Z=CalculAt_Unit(ROt_SpEd  ,KEg.contains(VK_X	),KEg.contains(VK_Z   ));
				if(!KEg.contains(VK_CONTROL))
				{
					NOd.FrEch_ConstL_Gom_DsNdnt((NOd_)->
												{	Orbit_Angl.Orbit(NOd_,X,Y,Z   );   });
				}
				else
				{
					double[] Origin=NOd.Get_LOc_CoP_As_ArA();
					if(KEg.contains(VK_ALT))
					{
						NOd.FrEch_ConstL_Gom_DsNdnt((DsNdnt)->
													{
														Orbit_Crcumfrnc.Orbit(Origin[0],Origin[1],Origin[2],
																			  DsNdnt,
																			  X,Y,Z,64);
												   });
					}
					else
					{
						NOd.FrEch_ConstL_Gom_DsNdnt((DsNdnt)->
													{
														Orbit_Crcumfrnc.Orbit(DsNdnt,
																			  X,Y,Z,64);
													});
					}
				}
				if(!KEg.contains(VK_CONTROL))
				{
					double ScAl=CalculAt_ScAl(SlId_ScAl,KEg.contains(VK_A),
														KEg.contains(VK_Q));
					if(    ScAl!=0)
					{	ScAl_NOd_Distnc(ScAl);   }
				}
			}
			else
			{
				ROt.Mov(ROt_SpEd  ,KEg.contains(VK_RIGHT),KEg.contains(VK_LEFT),
						ROt_SpEd  ,KEg.contains(VK_DOWN ),KEg.contains(VK_UP  ),
						ROt_SpEd  ,KEg.contains(VK_X    ),KEg.contains(VK_Z   ));
	//			ROt.Mov_(RIt.$ArA(),ROt_SpEd+CalculAt_Unit(KEg.contains(VK_RIGHT),KEg.contains(VK_LEFT)),
	//					  Up.$ArA(),ROt_SpEd*CalculAt_Unit(KEg.contains(VK_DOWN ),KEg.contains(VK_UP  )),
	//					 For.$ArA(),ROt_SpEd*CalculAt_Unit(KEg.contains(VK_X    ),KEg.contains(VK_Z   )));
			}
		}
		catch(Exception X)
		{	X.printStackTrace();   }

//		out.println( ", Up: "+Arrays.toString( Up.$ArA())+
//				", Forward: "+Arrays.toString(For.$ArA())+
//				  ", Right: "+Arrays.toString(RIt.$ArA()));

		Canvas.repaint();
	}

	// <editor-fold desc="PRs">
	public static String Dfalt_PRs=switch(1)
	{
		case  0->"C:\\Users\\Consc\\IdeaProjects\\CCJL\\CC.ConstL\\SOrc\\Java\\TSt_Clas.java";
		case  1->"C:\\Users\\Consc\\IdeaProjects\\Copilot_Graph\\src\\Util\\Colr_Pikr.java";
		default->throw new IllegalStateException("Unexpected value: "+1);
	};
	public        String       PRs=Dfalt_PRs;
	public void PRs_Java()
	{
		String PRs=ShO_FIl_Dialog(this,"Parse Java",LOAD,"*");
			new Java_PRsr(this).PRs(PRs);
			this.PRs=PRs;
	}
		public void RpRs_Java()
		{	new Java_PRsr(this).PRs(PRs);   }
	public void PRs_HTML()
	{
		String PRs=ShO_FIl_Dialog(this,"Parse HTML",LOAD,"*");
			new SimpleHtmlParser(this).PRs_FIl(PRs);
//			new HTML_PRsr(this).PRs(PRs);
			this.PRs=PRs;
	}
		public void RpRs_HTML()
		{	new Java_PRsr(this).PRs(PRs);   }
	//</editor-fold desc="PRs">

	public ConstL_Win()
	{
		Set_Gom_PArnt(new SpAc());

		Canvas=new Canvas_3D(this);
		add(Canvas,BorderLayout.CENTER);

		//<editor-fold desc="Butn">
		JPanel Butng=new JPanel(new GridLayout(0, 8, 4, 4));
		Point1$1<String,String> NAm_Promptr=Promptr.   NAm_Promptr.Bind_Com(this),
							 DisplA_Promptr=Promptr.DisplA_Promptr.Bind_Com(this);
		Ad_Butng(Butng,"Empty",C(this::MpT),"Open",C(this::RlOd_New_Graph),
					   "Save as",C(this::Prompt_SAv_ConstL),"Save"  ,C(this::RsAv_ConstL),"Backup",C(this::Bakup_ConstL),
					   "Load"   ,C(this::Prompt_LOd_ConstL),"Reload",C(this::RlOd_ConstL),
					   "Print",C(this::Print_Graph),

					   "Make node",C(()->{   MAk_NOd();   }),
					   "Connect",C((Runnable)this::Conect_AB),
							 "←",C((Runnable)this::Conect_BA),
					   "Disconnect",C(this::Disconect),
					   "Select parent"  ,C(this::SL_ConstL_Parnt_NOd),
					   "- geom"  ,C(this::SL_Gom_Parnt_NOd),
					   "Select child"   ,C(this::SL_ConstL_Child_NOd),
					   "- geom"   ,C(this::SL_Gom_Child_NOd),
					   "Sibling"   ,C(this::SL_Th_Sibling),
					   "Set node parent",C(this::Set_ConstL_Parnt),"Node unparent",C(this::ConstL_Unparnt),"Parthenogenicize"/* constell*/,C(this::PRthenogNcIz),"- geom",C(this::PRthenogNcIz_Gom),
					   "Set geom parent",C(this::Set_Gom_Parnt    ),"←",C(this::Set_Gom_Parnt_BA),"- keep tran",C(this::Set_Untrand_Gom_Parnt),"←",C(this::Set_Untrand_Gom_Parnt_BA),
					   "Set both parent",C(this::Set_Both_Parnt   ),
					   "Adopt"          ,C(()->{   Adopt();   }),

					   "Retype",C((EvNt)->{   Rtyp(NAm_Promptr);   }),
					   "Mimic" ,C((EvNt)->{   Mimc();   }),"←",C((EvNt)->{   Mimc_BA();   }),
					   "- →name",C(()->{   Rtyp_BAsd_On_NAm(NAm_Promptr);   }),
					   "Rename",C((EvNt)->
					   {   RnAm_NOd(Get_NOd_A(),NAm_Promptr);   }),
					   "Set display",C((EvNt)->
					   {   Set_NOd_DisplA(Get_NOd_A(),DisplA_Promptr);   }),
					   "Set both",C((EvNt)->
					   {   Set_NOd_NAm_Al_DisplA(Get_NOd_A(),NAm_Promptr);   }),

							"Snap to parent",C(this::Snap_NOd_$Parnt), "Align w/ grandparent",C(this:: AlIn_W_GParnt),
					   "Even w/ grandparent",C(this::	Evn_W_GParnt),"Uneven w/ grandparent",C(this::Unevn_W_GParnt),
					   // <editor-fold desc="GN">
					   "Extend child",C(()->{   XtNd_Child(NAm_Promptr);   }),"Extend parent",C((EvNt)->{   XtNd_Parnt(NAm_Promptr);   }),
					   "Split",C((Runnable)this::Split),"- branch",C((Runnable)this::Split_Branch),
					   "Copy" ,C(this::CoP_NOd)        ,"- branch",C(()->{   CoP_Branch(NAm_Promptr);   }),"\uD83D\uDCCB",C(this::CoP_NOd),
					   //</editor-fold>
//					   "Reattach",C((EvNt)->{   RplAc_NOd(Get_NOd_A(),Get_NOd_B(),);   }),
					   "Swap selection",C(this::Swap_SL),
					   "Select",C((EvNt)->{   SL_If_Presnt(NAm_Promptr);   }),"- from",C((EvNt)->{   SL_If_Presnt_From(NAm_Promptr);   }),"Is present?",C((EvNt)->{   Print_Is_Presnt(NAm_Promptr);   }),"- from",C((EvNt)->{   Print_Is_Presnt_From(NAm_Promptr);   }),
					   "Pick color",C(this::Pik_Colr),
					   "Check materials",C((EvNt)->{   Material_XplOrr.Chek_Mach(this);   }),
					   "Java",C(this::PRs_Java),"Reparse -",C(this::RpRs_Java),
					   "Python",C(this::PRs_Java),"Reparse -",C(this::RpRs_Java),
					   "HTML",C(this::PRs_HTML),
					   "Represent",C(()->
									 {
										 Reg_NOd(this,null,"Parse","NOd",new double[3]);
									 })
		);
		Butng.add(	  NOd_Typ_Ntry);
		Butng.add(Conectn_Typ_Ntry);
		Butng.addFocusListener(new FocusAdapter()
		{
			@Override
			public void focusGained(FocusEvent EvNt)
			{
				Component Com=KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();

				if(Com instanceof JTextField)
				{	return;   }

				Focus_Port();
			}
		});
		add(Butng,SOUTH);
		//</editor-fold>

		KEg=new HashSet<>();
		Canvas.addKeyListener(new KeyAdapter()
		{
			public void keyPressed (KeyEvent EvNt){   KEg.add	(EvNt.getKeyCode());   }
			public void keyReleased(KeyEvent EvNt){   KEg.remove(EvNt.getKeyCode());   }
		});

		new Timer(16,(EvNt)->
							 {	 Tik();   }).start();

		setTitle("Constellatory");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setVisible(true);
	}
		public static int New_ConstL_X_LNg=400,
						  New_ConstL_Y_LNg=400;
		@Override @Neds_Ovrid(NEds=Ok ) @Finishd(Is_Finishd=true)
		public ConstLAtn<NOd,Conectn> New_ConstLAtn()
		{
			ConstL_Win ConstL=new ConstL_Win();
			ConstL.setSize(New_ConstL_X_LNg,New_ConstL_Y_LNg);

			return ConstL;
		}
}