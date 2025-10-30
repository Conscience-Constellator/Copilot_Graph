package CC.ConstL.Copilot;

import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Bool.Trn.Onbl;
import CC.$.Q$.Point$;
import CC.ConstL.NOd_Typ;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr.RL_LOc_Havr_ConcrEt;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import static CC.Encycloped.Abs.Org.Syc.TXt.Num.Prep_DisplAd_Num;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.*;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import static CC.ConstL.NOd.RIt_RL_ID;

public class		   NOd extends RL_LOc_Havr_ConcrEt
  implements CC.ConstL.NOd<NOd,Conectn>, ConstL_PArnt
{
	private boolean Is_NAtv=true;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean  Is_NAtv()
		{	return      Is_NAtv;   }
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public       void Set_Is_NAtv(boolean Is)
		{	this.             Is_NAtv        =Is;   }

	//<	editor-fold desc="Typ">
	@Finishd(Is_Finishd=true)
	private NOd_Typ Typ;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final NOd_Typ Get_Typ()
		{return Typ;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public			void Set_Typ(NOd_Typ Typ)
		{this.Typ=Typ;}
	//</editor-fold>

	//<editor-fold desc="Parnt">
	@Finishd(Is_Finishd=true)
	private NOd Parnt_NOd;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final NOd Get_ConstL_PArnt()
		{	return Parnt_NOd;	}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public		void Set_ConstL_Parnt(NOd Parnt)
		{	Parnt_NOd=Parnt;   }
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public boolean Is_PRthenogNc()
		{
			return Get_Gom_PArnt()==
			Get_ConstL_PArnt();
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public boolean Is_Inbred()
		{
			return Get_Gom_PArnt() instanceof NOd Gom&&Gom.Get_ConstL_PArnt()==
													   Get_ConstL_PArnt();
		}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final RL_LOc_Havr Get_ConstL_Gom_StM()
	{
		return (Get_ConstL_PArnt() instanceof NOd Parnt)?Parnt.Get_ConstL_Gom_StM():
														 Get_Gom_PArnt();
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final void Both_Parnt(NOd Parnt)
	{
			   Parnt(Parnt);
		ConstL_Parnt(Parnt);
	}
	//</editor-fold>

	@Finishd(Is_Finishd=true)
	private LOc Dfalt_RL_LOc;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public	LOc Get_Dfalt_LOc()
		{
			return Dfalt_RL_LOc;
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_Dfalt_LOc(LOc LOc)
		{
			Dfalt_RL_LOc=LOc;
			Get_RL_LOc().Set_LOc(LOc);
		}

	public Object LOc_Mangr;

	//<	editor-fold desc="TXt">
	@Finishd(Is_Finishd=true)
	private String ID,NAm,DisplA;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final String Get_ID()
		{return ID;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public		   void Set_ID(String ID)
		{this.ID=ID;}
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final String Get_NAm()
		{return NAm;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public		   void Set_NAm(String NAm)
		{this.NAm=NAm;}
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final String Get_DisplAd_NAm()
		{return DisplA;}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public		   void Set_DisplAd_NAm(String DisplA)
		{this.	DisplA=DisplA;}
	//</editor-fold desc="TXt">
	//</editor-fold>
	@Finishd(Is_Finishd=true)
	private List<NOd> Childrn=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final List<NOd> Get_Childrn()
		{return					   Childrn;}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public void FrEch_ConstL_Gom_Child(Point$<NOd> Do)
			{FrEch_Child(Do,NOd::Is_PRthenogNc);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public void FrEch_ConstL_Gom_DsNdnt(Point$<NOd> Do)
				{
					FrEch_Child((NOd)->
								{
									Do.Point$(NOd);
									NOd.FrEch_ConstL_Gom_DsNdnt(Do);
								});
				}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public double[] Get_AvAlbl_Child_LOc()
		{	return new double[]{10,0,0};   }
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public NOd MAk_ConstL_Child()
		{
			List<NOd> Childrn=Get_Childrn();
			NOd Child=new NOd((!Childrn.isEmpty())?Childrn.getLast():this,this,Get_AvAlbl_Child_NAm(),"NOd",Get_AvAlbl_Child_LOc());
			Ad_ConstL_Child(Child);

			return Child;
		}

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	public void Insrt(NOd Parnt,
					  NOd Child)
	{
		Parnt. Ad_ConstL_Child(this);
		Child.Set_ConstL_Parnt(this);
	}

	public boolean Is_Visbl=true;

	public Object DAtm;

	public Intractn_Handlr Intractn_Handlr;
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public Object Intract(Object In)
	{	return Intractn_Handlr.Handl_Intractn(In);	 }

	public Onbl SL_Lisnr;
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void On_SL(Object In)
		{SL_Lisnr.Trn_On(In);}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void On_UnsL(Object In)
		{SL_Lisnr.Trn_Of(In);}

	@Finishd(Is_Finishd=true)
	private List<Conectn> Conectng=new ArrayList<>();
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final List<Conectn> Get_Conectng()
		{return Conectng;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public boolean Is_LOclIzbl(Conectn Conectn)
	{
		return Conectn.Get_NOd_A()==this&&
			 (!Conectn.RpresNts_Lin_RL_W(this))&&
			   Conectn.Is_NAtv();
	}

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public String toString()
	{
		double[] LOc=Get_LOc_CoP_As_ArA();
		String ID=Get_ID		 (),
		   DisplA=Get_DisplAd_NAm();
		RL_LOc_Havr Gom_Parnt=Get_Gom_PArnt();

		return Get_Typ().Get_NAm()+':'+ID+((!Get_NAm().equals(DisplA))?
			'('+Get_DisplAd_NAm()+')':
			MpT)+'{'+Childrn.size()+
			"}@X:"+Prep_DisplAd_Num(LOc[0])+
			", Y:"+Prep_DisplAd_Num(LOc[1])+
			", Z:"+Prep_DisplAd_Num(LOc[2])+
			((Gom_Parnt!=Get_ConstL_PArnt())?
				' '+String.valueOf((Gom_Parnt instanceof NOd NOd)?RIt_RL_ID(ID,NOd.Get_ID()):
																  ((Gom_Parnt==Get_ConstL_Gom_StM())?"Constell geom stem":
																									 Gom_Parnt)):
				"");
	}

	/*Must have A, geometric parent, location, & type.
	* Geometric, may be constellation, parent.
	* Display may be name.*/
	public NOd(RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
			   String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
	{
		super(Gom_Parnt,LOc_SOrc);
		ConstL_Parnt(ConstL_Parnt);

		UpdAt_NAm(NAm);
		Set_DisplAd_NAm(DisplA);
		Set_Typ(Typ_SOrc);
	}
		@Finishd(Is_Finishd=true)
		public NOd(RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
				   String NAm,Object Typ_SOrc,Object LOc_SOrc)
		{
			this(Gom_Parnt,ConstL_Parnt,
				 NAm,NAm,Typ_SOrc,LOc_SOrc);
		}
	@Finishd(Is_Finishd=true)
	public NOd(NOd Parnt,
			   String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
	{
		this(Parnt,Parnt,
			 NAm,DisplA,Typ_SOrc,LOc_SOrc);
	}
		@Finishd(Is_Finishd=true)
		public NOd(NOd Parnt,
				   String NAm,Object Typ_SOrc,Object LOc_SOrc)
		{
			this(Parnt,
				 NAm,NAm,Typ_SOrc,LOc_SOrc);
		}
}