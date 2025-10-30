package CC.ConstL.Copilot;

import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
import org.jetbrains.annotations.NotNull;

import CC.ConstL.Conectn.Conectn_Imp;
import CC.$.Q3$1.Int3$1;
import CC.ConstL.ConstLAtn;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static CC.Encycloped.Abs.Scal.Gom.LOc_Havr.Get_Avrg_LOc;
import static CC.List.BAs_ArA.ABC;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Conectn
	 extends Conectn_Imp<NOd,Conectn>
{
	@Finishd(Is_Finishd=true)
	private Color Colr;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Color Get_Colr()
		{return Colr;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_Colr(@NotNull Color Colr)
		{this.Colr=Colr;}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Int3$1 Get_Mixr()
		{return Get_Typ().Get_Mixr();}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void UpdAt_Colr()
		{
			Set_Colr(Get_Mixr().Int3$1(Get_Typ	().Get_ARGB(),
									   Get_NOd_A().Get_ARGB(),
									   Get_NOd_B().Get_ARGB()));
		}

	//<editor-fold desc="NOd">
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public double[] Get_StRt_LOc()
		{	return Get_NOd_A().Get_LOc_CoP_As_ArA();   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public		void Set_NOd_A(NOd A)
	{
		if(Get_NOd_A() instanceof NOd Old)
		{
			Set_UpdAt_DpNdNC(Old,A);
			Old.Get_Conectng().remove(this);
		}
		else
		{
			A.Ad_UpdAt_Lisnr(this);
		}
		A.Get_Conectng().add(this);
		super.Set_NOd_A(A);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public double[] Get_Nd_LOc  ()
		{	return Get_NOd_B().Get_LOc_CoP_As_ArA();   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public		void Set_NOd_B(NOd B)
	{
		if(Get_NOd_B() instanceof NOd Old)
		{
			Set_UpdAt_DpNdNC(Old,B);
			Old.Get_Conectng().remove(this);
		}
		else
		{
			B.Ad_UpdAt_Lisnr(this);
		}
		B.Get_Conectng().add(this);
		super.Set_NOd_B(B);
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public      boolean RpresNts_Gom_Lin_RL()
	{	return          RpresNts_Gom_Lin_RL_W(Get_NOd_A());   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public      boolean RpresNts_Gom_Lin_RL_W(NOd NOd)
	{	return Get_NOd_B().Is_In_Gom_Lin_RL_W(NOd);   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public      boolean RpresNts_Lin_RL()
	{	return          RpresNts_Lin_RL_W(Get_NOd_A());   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public      boolean RpresNts_Lin_RL_W(NOd NOd)
	{
		NOd B=Get_NOd_B();

		return B.Is_In_ConstL_Lin_RL_W(NOd)|
			   B.   Is_In_Gom_Lin_RL_W(NOd);
	}
	//</editor-fold desc="NOd">
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public void Get_Midl_Vrtices(List<double[]> List)
	{}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public List<double[]> Get_Midl_Vrtices()
		{
			List<double[]>   List=new ArrayList<>();
			Get_Midl_Vrtices(List);

			return           List;
		}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public void Get_Vrtices(List<double[]> List)
	{
		List.add(Get_StRt_LOc());
		Get_Midl_Vrtices     (List);
		List.add(Get_Nd_LOc  ());
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public List<double[]> Get_Vrtices()
		{
			List<double[]> List=new ArrayList<>();
			Get_Vrtices(   List);

			return         List;
		}

	//<editor-fold desc="Cache">
	@Finishd(Is_Finishd=true)
	private double LNg;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final double Get_LNg()
		{	return LNg;   }
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final void Set_LNg(double LNg)
		{	this.LNg=LNg;   }
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public double CalculAt_LNg()
		{return Hyp(Get_NOd_A(),Get_NOd_B());}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void UpdAt_LNg()
		{Set_LNg(CalculAt_LNg());}

	@Finishd(Is_Finishd=true)
	private double[] LOc;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public double[] Get_LOc()
		{return LOc;}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public void Get_LOc_CoP(double[] Rsult)
		{ABC(Rsult,LOc);}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public double[] Get_LOc_CoP()
		{return ABC(LOc);}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void CalculAt_LOc(double[] LOc)
		{Get_Avrg_LOc(LOc,Get_NOd_A(),Get_NOd_B());}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void UpdAt_LOc()
		{CalculAt_LOc(LOc);}
	//</editor-fold desc="Cache">

	/**Not functional for now.*/
	public String ID;

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void Set(Object Typ_SOrc,NOd A,NOd B)
	{
		LOc=new double[3];
		super.Set(Typ_SOrc,A,B);
	}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public void UpdAt()
	{
		UpdAt_LNg();
		UpdAt_LOc();
		UpdAt_Colr();
//		UpdAtbl.super.UpdAt();
	}

	public boolean Is_Visbl=true;

	@Finishd(Is_Finishd=true)
	public Conectn(Object Typ_SOrc,
				   NOd A,NOd B)
	{super(Typ_SOrc,A,B);}
		@Finishd(Is_Finishd=true)
		public Conectn(Object Typ_SOrc,
					   NOd A,NOd B,boolean Rvrs)
		{super(Typ_SOrc,A,B,Rvrs);}

		@Finishd(Is_Finishd=true)
		public Conectn(Object Typ_SOrc,
					   ConstLAtn Graph,Object A,Object B)
		{super(Typ_SOrc,Graph,A,B);}
			@Finishd(Is_Finishd=true)
			public Conectn(Object Typ_SOrc,
						   ConstLAtn Graph,Object A,Object B,boolean Rvrs)
			{super(Typ_SOrc,Graph,A,B,Rvrs);}
}