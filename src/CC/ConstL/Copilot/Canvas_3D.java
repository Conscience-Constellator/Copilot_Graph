package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$Q.Point1$1;
import CC.ConstL.Conectn_Typ;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D.Double;
import java.util.*;
import java.util.List;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.QOt;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Invrs_SqAr;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.ScAl_A;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr. Set_A;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static Util.BAsd_On_Num.BAsd_On_Div_By_1;
import static Util.Gom_Util.LOc$String;
import static Util.Gom_Util.ROt$String;
import static Util.Graphc_Util.Draw_Crcl;
import static java.awt.BasicStroke.CAP_ROUND;
import static java.awt.BasicStroke.JOIN_ROUND;
import static java.awt.Color.*;
import static java.awt.event.KeyEvent.*;
import static java.lang.Double.MAX_VALUE;
import static java.lang.Math.*;
import static CC.Point.Point_Util.Count_Object;

public class Canvas_3D
	 extends JPanel
{
	private final ConstL_Win Editr;

	public static double Drag_ScAl=.01,
							 Factr=.05;

	public static void ScAl3(LOc Up,double Up_ScAl,
							 LOc For,double For_ScAl,
							 LOc RIt,double RIt_ScAl)
	{
		Up.ScAl(Up_ScAl);
		For.ScAl(For_ScAl);
		RIt.ScAl(RIt_ScAl);
	}
	public Canvas_3D(ConstL_Win Editr)
	{
		this.Editr=Editr;
		setBackground(Editr.Get_Bakground());
		setFocusable(true);
		requestFocusInWindow();
		addMouseListener(new MouseAdapter()
		{
			public void mousePressed(MouseEvent EvNt)
			{
				Point Point=EvNt.getPoint();
				Editr.UpdAt_Mous_Point(Point);
				NOd NOd=Pik_NOd(Point);
				Conectn Conectn=Pik_Conectn(Point);
				if(SwingUtilities.isLeftMouseButton(EvNt))
				{
					Editr.SL_NOd_A	  (NOd);
					Editr.SL_Conectn_A(Conectn);
//					if(!(Editr.Dragng_NOd&&
//						 Editr.Conect_From!=null))
//					{
//						if(Hit!=null&&
//						   Hit!=Editr.Conect_From)
//						{
//							Editr.Reg_Conectn(Editr.Conect_From,Hit);
//						}
//						Editr.Conect_From=null;
//					}
				}
				if(SwingUtilities.isRightMouseButton(EvNt))
				{
					Editr.SL_NOd_B	  (NOd);
					Editr.SL_Conectn_B(Conectn);
				}
				Editr.Drag_RsOrc.StRt_Dragng_Object(NOd,EvNt);

				repaint();
				requestFocusInWindow();
			}
			public void mouseReleased(MouseEvent EvNt)
			{
				if(Editr.Drag_RsOrc.Drag_EvNt instanceof MouseEvent Old&&
										 EvNt.getButton()==			Old.getButton())
				{  Editr.Drag_RsOrc.   Nd_Object_Drag();}else
				{  Editr.Drag_RsOrc.Cancl_Object_Drag();}
			}
		});
//		addMouseMotionListener(new MouseMotionAdapter()
//		{
//			public void mouseDragged(MouseEvent e)
//			{
//				Point p=e.getPoint();
//				int dx=p.x-graphEditor.lastMouse.x;
//				int dy=p.y-graphEditor.lastMouse.y;
//				if(graphEditor.draggingNode&&graphEditor.selected!=null)
//				{
//					// move node in view plane
//					double factor=0.05;
//					graphEditor.selected.LOc=graphEditor.selected.LOc
//						.Ad_(new Vectr_3(dx*factor,-dy*factor,0));
//				}
//				else if(SwingUtilities.isMiddleMouseButton(e)||
//					SwingUtilities.isLeftMouseButton(e)&&graphEditor.selected==null)
//				{
//					// rotate camera
//					graphEditor.yaw+=dx*0.01;
//					graphEditor.pitch+=dy*0.01;
//					graphEditor.pitch=Math.max(-Math.PI/2,Math.min(Math.PI/2,graphEditor.pitch));
//				}
//				graphEditor.lastMouse=p;

//				repaint();
//			}
//		});
		addMouseMotionListener((false)?
			new MouseMotionAdapter()
			{
				public void mouseDragged(MouseEvent EvNt)
				{
					Point Point=EvNt.getPoint(),
							Old=Editr.Get_Mous_Point();
					int Drag_X=Point.x-
								 Old.x,
						Drag_Y=Point.y-
								 Old.y;


					if(EvNt.isControlDown())
					{
						// Ctrl+drag = roll
						Editr.Get_ROt().Mov_COrd(2,Drag_X*Drag_ScAl);
					}
					else if(SwingUtilities.isMiddleMouseButton(EvNt) //||
	//					   (SwingUtilities.isLeftMouseButton(EvNt)&&Editr.SLectd==null)
					)
					{
						LOc ROt=Editr.Get_ROt();
							ROt.Mov(Drag_X*Drag_ScAl,
									Drag_Y*Drag_ScAl,
									0);
						Editr.Get_ROt().Set_COrd(1,
							max(-PI/2,
							min(+PI/2,Editr.Get_ROt().Get_COrd(1))));
					}
					else if(Editr.Drag_RsOrc.Get_Dragd_Object() instanceof NOd NOd)
					{
						NOd.Mov(+Drag_X*Factr,
								-Drag_Y*Factr,
								0);
					}

					Editr.UpdAt_Mous_Point(Point);

					repaint();
				}
			}:
			new MouseMotionAdapter()
			{
				public void mouseDragged(MouseEvent EvNt)
				{
					Point	   Point=EvNt.getPoint(),
							     Old=Editr.Last_Mous;
					int Drag_X=Point.x-Old.x,
						Drag_Y=Point.y-Old.y;

					boolean Ctrl=EvNt.isControlDown();
						 if(SwingUtilities.isMiddleMouseButton(EvNt))
					{
						Editr.PlAn_Or_Rol_ROt(Drag_X*Drag_ScAl,
											  Drag_Y*Drag_ScAl,
												  Ctrl);
					}
					else if(Editr.Drag_RsOrc.Is_Dragng_Object())
					{
						LOc RIt=new LOc(Editr.RIt.$ArA()),
							 Up=new LOc(Editr.Up .$ArA()),
							For=new LOc(Editr.For.$ArA());
						if(!Ctrl)
						{
							ScAl3(Up,-Drag_Y*Factr,
								 For,0,
								 RIt,+Drag_X*Factr);
						}
						else
						{
							ScAl3(Up,0,
								  For,Hyp(
										  +Drag_X,
										  -Drag_Y)*Factr,
								  RIt,0);
						}
						Editr.Drag_RsOrc.Get_Dragd_Object().Mov(RIt.$ArA(),
																 Up.$ArA(),
																For.$ArA());
					}

					Editr.UpdAt_Mous_Point(Point);

					repaint();
				}
			}
		);
		addKeyListener(new KeyListener()
		{
			@Override
			public void keyTyped(KeyEvent EvNt)
			{
				boolean Alt=EvNt.isAltDown();
				switch(EvNt.getKeyCode())
				{
					case VK_C	  ->{Editr.Try_Conect_AB();}
					case VK_V	  ->{Editr.Try_Conect_BA();}
					case VK_DELETE->{Editr.DlEt_NOd();}
					case VK_R	  ->
					{
						if(Alt)
						{	Editr.ClEr_ROt     ();   }
					}
					case VK_L	  ->
					{
						if(Alt)
						{	Editr.Snap_$Origin();   }
					}
				}
			}
			@Override
			public void keyPressed(KeyEvent EvNt)
			{
				switch(EvNt.getKeyCode())
				{
					case VK_DELETE->
					{	Editr.DlEt_NOd();   }
					case VK_W->
					{
						if(EvNt.isControlDown())
						{	Editr.XtNd_LIn();   }
					}
					case VK_D->
					{
						if(EvNt.isControlDown())
						{
							if(EvNt.isShiftDown())
							{	Editr.Split_Branch();   }
							else
							{	Editr.Split       ();   }
						}
					}
					case VK_A->
					{
						if(!EvNt.isShiftDown())
						{
							if(EvNt.isControlDown())
							{	Editr.Snap_NOd_B_$A();   }
							else
							{	Editr.Snap_NOd_A_$B();   }
						}
						else if(EvNt.isControlDown()&&!Editr.KEg.contains(VK_Q))
						{	Editr.ScAl_NOd_Distnc(pow(Editr.SlId_ScAl_By,+1));   }
					}
					case VK_Q     ->
					{
						if(EvNt.isControlDown()&&!Editr.KEg.contains(VK_A))
						{	Editr.ScAl_NOd_Distnc(pow(Editr.SlId_ScAl_By,-1));   }
					}
					case VK_S->
					{
						if(EvNt.isControlDown())
						{
							if(EvNt.isShiftDown())
							{	Editr.Prompt_SAv_ConstL();   }
							else
							{	Editr.RsAv_ConstL();   }
						}
					}
					case VK_L->
					{
						if(EvNt.isControlDown())
						{
							if(EvNt.isShiftDown())
							{	Editr.Prompt_LOd_ConstL();   }
							else
							{	Editr.RlOd_ConstL();   }
						}
					}
					case VK_T->
					{	Editr.TLeport_$NOd();   }
					case VK_H->
					{	Editr.Absorb_Typ();   }
				}
			}
			@Override
			public void keyReleased(KeyEvent EvNt)
			{}
		});
	}

	//<editor-fold desc="Draw">
	public static double
			TXt_VisbliT_Solid=256,	  TXt_VisbliT_FAdd=	   TXt_VisbliT_Solid*2,	   TXt_VisbliT_FAd_Rang=	TXt_VisbliT_FAdd-	 TXt_VisbliT_Solid,
		Conectn_VisbliT_Solid=384,Conectn_VisbliT_FAdd=Conectn_VisbliT_Solid*2,Conectn_VisbliT_FAd_Rang=Conectn_VisbliT_FAdd-Conectn_VisbliT_Solid,
			NOd_VisbliT_Solid=512,	  NOd_VisbliT_FAdd=	   NOd_VisbliT_Solid*2,	   NOd_VisbliT_FAd_Rang=	NOd_VisbliT_FAdd-	 NOd_VisbliT_Solid;
	public static double Calc_FAd(double Distnc,double Solid,double Rang)
	{return 1D-((Distnc-Solid)/Rang);}
	public int TXt_Vectr_X=+5,
			   TXt_Vectr_Y=-5,
				 ChR_X_LNg=7,
				 ChR_X_Rad=ChR_X_LNg/2;
	public static Drawr
			  NOd_Drawr,
		  Conectn_Drawr;
	public static String Conectns$String(List<Conectn> Conectng)
	{
		Map<Conectn_Typ,Integer> Typg=new HashMap<>();
		for(Conectn Conectn:Conectng)
		{
			Conectn_Typ Typ=Conectn.Get_Typ();
			Typg.put(Typ,(Typg.containsKey(Typ))?Typg.get(Typ)+1:
															   1);
		}
		int Conectn_Num=Conectng.size(),
				Typ_Num=	Typg.size();

		return Conectn_Num+" of "+((Typ_Num==1			)?"type "+QOt(Conectng.getFirst().Get_Typ().Get_NAm()):
								  ((Typ_Num==Conectn_Num)?"unique":
														  Typ_Num )+" types");
	}
	public static String Conectng$String(List<Conectn> Conectng,NOd A,NOd B)
	{
		return BAsd_On_Div_By_1(Conectng,()->{   return null;   },
							   (Conectn   )->{   return Conectn.Get_Dr_String(A,B)+' '+
																  Conectn.Get_Typ().Get_NAm();   },
										 Canvas_3D::Conectns$String);
	}
	public static int Dfalt_Rad=switch(1)
								{
									/*For inverse square.*/
									case 0->1_6384;
									/*For divided-by-distance.*/
									case 1->  2048;
									default->throw new IllegalStateException("Unexpected value: "+0);
								};
	public static float Dfalt_Thikns=switch(1)
									 {
										 /*Thick.*/
										 case 0->1000;
										 /*.*/
										 case 1-> 256;
										 default->throw new IllegalStateException("Unexpected value: "+0);
									 };
	public static boolean Do_Draw_Hovr_HIlIt=false;
	public void Invrt_If(Point Point,boolean Do)
	{
		if(Do)
		{
			Point.setLocation(-Point.x,
							  -Point.y);
		}
	}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void paintComponent(Graphics Graphcs_)
	{
		super.paintComponent(Graphcs_);
		Graphics2D Graphcs=(Graphics2D)Graphcs_;
		int X_LNg=getWidth(),
			Y_LNg=getHeight();
		double[] POV=Editr.Cam.POV.$ArA();
		LOc ROt=Editr.Get_ROt();
		double Aspect=(double)X_LNg/Y_LNg,
					F=1/tan(Editr.FOV/2);
		//build view matrix (camera)
		//we'll rotate & translate points manually
		double[] StOr=new double[3];
		double Distnc;
		double NEr=Editr.NEr;

		Color A_Colr=Editr. SL_A_Colr,
			  B_Colr=Editr. SL_B_Colr,
			 AB_Colr=Editr.SL_AB_Colr,
		   Hovr_Colr=Editr. Hovr_Colr;
		//<editor-fold desc="Conectn">
		Conectn Conectn_A=Editr.Get_Conectn_A(),
				Conectn_B=Editr.Get_Conectn_B();
		List<Conectn>		 Conectng=Editr.Get_Conectng();
		Point Point_1=new Point(),
			  Point_2=new Point(),
			  Point_3=new Point();
		for( Conectn Conectn:Conectng)
		{
			if(!Conectn.Is_Visbl)
			{	continue;   }

			Conectn.CalculAt_LOc(StOr);
			Distnc=		 Hyp(POV,StOr);
			if(true||Distnc<Conectn_VisbliT_Solid)
			{
				Conectn.Get_NOd_A().Get_LOc_CoP_As_ArA(StOr);
				double A_Depth=Project(StOr,X_LNg,Y_LNg,F,Aspect,Point_1);
				Conectn.Get_NOd_B().Get_LOc_CoP_As_ArA(StOr);
				double B_Depth=Project(StOr,X_LNg,Y_LNg,F,Aspect,Point_2);
				if(    A_Depth>=NEr&&
					   B_Depth>=NEr)
				{
					Invrt_If(Point_1,A_Depth<0);
					Invrt_If(Point_2,B_Depth<0);

					Color	   Colr=Conectn.Get_Colr();
					Graphcs.setColor((true||Distnc<NOd_VisbliT_FAdd)?
							   Colr:
						ScAl_A(Colr,
							   (float)Calc_FAd(Distnc,Conectn_VisbliT_Solid,Conectn_VisbliT_FAd_Rang)
//							   255/(Distnc-TXt_VisbliT ))*8 )
						));
					Graphcs.setStroke(new BasicStroke(Dfalt_Thikns/(float)Distnc,CAP_ROUND,JOIN_ROUND));
					Graphcs.drawLine(Point_1.x,Point_1.y,
									 Point_2.x,Point_2.y);
					if(Conectn==Editr.Get_Conectn_A())
					{
						Graphcs.setColor(A_Colr);
						Graphcs.drawLine(Point_1.x,Point_1.y,
										 Point_2.x,Point_2.y);
					}

					if(Do_Draw_Hovr_HIlIt)
					{
						Conectn.Get_LOc_CoP(StOr);
						if(Project(StOr,X_LNg,Y_LNg,F,Aspect,Point_3)<NEr)
						{
							double Rad=Point_3.distance(Point_1);
							boolean Is_Hovrd_Ovr=Is_Conectn_Hovrd_Ovr(Editr.Last_Mous,Point_3,Rad);
							if(Is_Hovrd_Ovr)
							{
								Graphcs.setColor(Hovr_Colr);
								Graphcs.drawLine( Point_1.x,Point_1.y,
												  Point_2.x,Point_2.y);
								Draw_Crcl(Graphcs,Point_3.x,Point_3.y,(int)Rad);
							}
						}
					}
					HIlIt:
					{
						Color HIlIt_Colr;
						if(    Conectn==Conectn_A)
						{
							if(Conectn==Conectn_B)
							{	HIlIt_Colr=AB_Colr;   }
							else
							{	HIlIt_Colr= A_Colr;   }
						}
						else
						{
							if(Conectn==Conectn_B)
							{	HIlIt_Colr= B_Colr;   }
							else
							{	break HIlIt;   }
						}
						Graphcs.setColor(HIlIt_Colr);
						Graphcs.drawLine(Point_1.x,Point_1.y,
										 Point_2.x,Point_2.y);
					}
				}
			}
		}
		//</editor-fold>
		//<editor-fold desc=  "NOd">
		Point1$1<NOd,String> DisplA_TXt_Getr=NOd::Get_DisplAd_NAm;
		NOd             NOd_A=Editr.Get_NOd_A(),
						NOd_B=Editr.Get_NOd_B();
		Collection<NOd> NOdg =Editr.Get_NOdg().values();
		for(NOd NOd:NOdg)
		{
			if(!NOd.Is_Visbl)
			{	continue;   }

			NOd.Get_LOc_CoP_As_ArA(StOr);
			Distnc	   =   Hyp(POV,StOr);
			if(Project(            StOr,X_LNg,Y_LNg,F,Aspect,Point_1)<NEr)
			{	continue;   }
			int Rad=(int)(switch(1)
			{
				case  0->Invrs_SqAr(Dfalt_Rad,Distnc);
				case  1->           Dfalt_Rad/Distnc;
				default->throw new IllegalStateException("Unexpected value: " + 0);
			});
			Shape Crcl=new Double(Point_1.x-Rad/2F,Point_1.y-Rad/2F,
												Rad,				 Rad);
			Color Colr=NOd.Get_Colr();
			String DisplA=DisplA_TXt_Getr.Point1$1(NOd);
			if( Distnc<NOd_VisbliT_FAdd)
			{
				Graphcs.setColor((Distnc<NOd_VisbliT_Solid||true)?
						   Colr:
					ScAl_A(Colr,
						(float)Calc_FAd(Distnc,NOd_VisbliT_Solid,NOd_VisbliT_FAd_Rang)
//						  255/(Distnc-TXt_VisbliT ))*8 )
					));
				Graphcs.fill(Crcl);
			}
			if(Distnc<TXt_VisbliT_FAdd)
			{
//				Color Colr=;
				Graphcs.setColor((Distnc<TXt_VisbliT_Solid||true)?
						   Colr:
					ScAl_A(Colr,
						(float)Calc_FAd(Distnc,TXt_VisbliT_Solid,TXt_VisbliT_FAd_Rang)
//						  255/(Distnc-TXt_VisbliT_Solid))*8)
					));

				Graphcs.drawString(DisplA,
								   Point_1.x-(DisplA.length()*ChR_X_Rad),Point_1.y+TXt_Vectr_Y);
			}

			HIlIt:
			{
				Color HIlIt_Colr;
				if(    NOd==NOd_A)
				{
					if(NOd==NOd_B)
					{	HIlIt_Colr=AB_Colr;   }
					else
					{	HIlIt_Colr= A_Colr;   }
				}

				else
				{
					if(NOd==NOd_B)
					{	HIlIt_Colr= B_Colr;   }
					else
					{	break HIlIt;   }
				}
				Graphcs.setColor(HIlIt_Colr);
				Graphcs.draw(Crcl);
				Graphcs.drawString(DisplA,
								   Point_1.x-(DisplA.length()*ChR_X_Rad),Point_1.y+TXt_Vectr_Y);
			}
		}
		//</editor-fold>
		//< editor-fold desc="HUD">
		Graphcs.setColor(white);
		double[] ConstL_LOc=Editr.Get_LOc_CoP_As_ArA();
		Graphcs.drawString("Cam: @"+LOc$String.Point1$1(POV)+' '+
									ROt$String.Point1$1(ROt)
//						   +", X: "+Prep_DisplAd_Num(ConstL_LOc[0])
//						   +", Y: "+Prep_DisplAd_Num(ConstL_LOc[1])
//						   +", Z: "+Prep_DisplAd_Num(ConstL_LOc[2])
															   ,0,10);
		Graphcs.drawString(		 "Nodes: "+NOdg	.size()+
		'('+
			"orphan: "+Editr.Get_Orphng().size()+','+
			"selected: "+Count_Object(NOd_A,NOd_B)+
		')',0,20);
		Graphcs.drawString(          "A: "+NOd_A          ,0,30);
		Graphcs.drawString(          "B: "+NOd_B          ,0,40);
		Graphcs.drawString("Connections: "+Conectng.size()+
		'('+(
			(NOd_A!=null)?
				(NOd_B!=null)?
					  "between: "+Conectng$String(Editr.Get_Conectng(NOd_A,NOd_B),NOd_A,NOd_B)      :
					"involving: "+				  Editr.Get_Conectng(NOd_A      ).size():
				(NOd_B!=null)?
					"involving: "+				  Editr.Get_Conectng(      NOd_B).size():
					""
		)+')',0,50);
//		Graphcs.drawString(		"Up: "+Editr.Up ,0,60);
//		Graphcs.drawString("Forward: "+Editr.For,0,70);
//		Graphcs.drawString(	 "Right: "+Editr.RIt,0,80);
		//</editor-fold>
	}
	//world->camera->projection
	public double Project(double[] Vectr,
		int X_LNg,int Y_LNg,double f,double Aspect,Point Point)
	{
		//World→cam translation
		LOc Vectr_=new LOc(Vectr);
		LOc ROt=Editr.Get_ROt();
		Vectr_.Unmov(Editr.Cam.POV);
		double X=Vectr_.Get_COrd(0),Y=Vectr_.Get_COrd(1),Z=Vectr_.Get_COrd(2),
			   I=   ROt.Get_COrd(0),J=   ROt.Get_COrd(1),K=   ROt.Get_COrd(2);
		//precompute sine/cosines
		double Cos_Y=cos(-I),SIn_Y=sin(-I),
			   Cos_X=cos(-J),SIn_X=sin(-J),
			   Cos_Z=cos(-K),SIn_Z=sin(-K);
		//1) yaw around Y
		double x1=+X*Cos_Y+Z*SIn_Y,
			   Z1=-X*SIn_Y+Z*Cos_Y,
			   Y1=+Y;
		//2) pitch around X
		double Y2=Y1*Cos_X-Z1*SIn_X;
		double Z2=Y1*SIn_X+Z1*Cos_X;
		double X2=x1;
		//3) roll around Z
		double X3=X2*Cos_Z-Y2*SIn_Z;
		double Y3=X2*SIn_Z+Y2*Cos_Z;
		double Z3=Z2;
		//clip behind near plane
//		if(Z3<=Editr.NEr)
//		{	return null;   }
		// perspective
		double Prspectv_X=(X3*f/Aspect)/Z3;
		double Prspectv_Y=(Y3*f)/Z3;
		//to screen
		int SX=(int)((+Prspectv_X+1)*.5*X_LNg),
			SY=(int)((-Prspectv_Y+1)*.5*Y_LNg);

		Point.setLocation(SX,SY);
		return Z3;
	}
	//</editor-fold>

	public boolean Is_Conectn_Hovrd_Ovr(Point Crsr,Point CNtr,double Rad)
	{	return CNtr.distance(Crsr)<Rad;   }
		public boolean Is_Conectn_Hovrd_Ovr(Point Crsr,Point CNtr,Point Nd)
		{	return Is_Conectn_Hovrd_Ovr(Crsr,CNtr,CNtr.distance(Nd));   }
	public NOd Pik_NOd(Point Crsr,NOd Old)
	{
		NOd New=null;
		int X_LNg=getWidth (),
			Y_LNg=getHeight();
		double Distnc=MAX_VALUE,
			   F=1/tan(Editr.FOV/2),
			   Aspect=(double)X_LNg/Y_LNg,
			   NEr=Editr.NEr;
		double[] POV=Editr.Cam.POV.$ArA(),
		NOd_LOc		=new double[3];
		Point Point=new Point();
		for(NOd NOd:Editr.Get_NOdg().values())
		{
			NOd.Get_LOc_CoP_As_ArA(NOd_LOc);

			if( Project(NOd_LOc,
			X_LNg,Y_LNg,
			F,Aspect,Point)<NEr)
			{	continue;   }

			if(Point.distance(Crsr)<10)
			{
				if(NOd!=Old)
				{
					double New_Distnc=Hyp(POV,NOd_LOc);
					if(Distnc>New_Distnc)
					{
						New=NOd;
						Distnc=New_Distnc;
					}
				}
				else
				{	New=Old;   }
			}
		}
		return New;
	}
		public NOd Pik_NOd(Point Crsr)
		{	return Pik_NOd(Crsr,Editr.Get_NOd_A());   }
	public Conectn Pik_Conectn(Point Crsr,Conectn Old)
	{
		Conectn New=null;
		int X_LNg=getWidth (),
			Y_LNg=getHeight();
		double Distnc=MAX_VALUE,
			   F=1/tan(Editr.FOV/2),
			   Aspect=(double)X_LNg/Y_LNg,
			   NEr=Editr.NEr;
		double[] POV=Editr.Cam.POV.$ArA(),
			Conectn_LOc	=new double[3];
		Point Point=new Point();
		for(Conectn Conectn:Editr.Get_Conectng())
		{
			Conectn.Get_LOc_CoP(Conectn_LOc);

			if(Project(Conectn_LOc,
					   X_LNg,Y_LNg,
					   F,Aspect,Point)<NEr)
			{	continue;   }

			if( Point.distance(Crsr)<10)
			{
				if(Conectn!=Old)
				{
					double New_Distnc=Hyp(POV,Conectn_LOc);
					if(Distnc>New_Distnc)
					{
						New	  =Conectn;
						Distnc=New_Distnc;
					}
				}
				else
				{	New=Old;   }
			}
		}
		return New;
	}
		public Conectn Pik_Conectn(Point Crsr)
		{return Pik_Conectn(Crsr,Editr.Get_Conectn_A());}
}