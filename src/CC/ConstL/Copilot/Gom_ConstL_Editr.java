package CC.ConstL.Copilot;

import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.MpT;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.QOt;
import CC.ConstL.ConstL_Editr;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import java.util.List;
import CC.$.Q$Q.Point1$1;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import static CC.List.List_X.Gar_A_BfOr_B;
import static CC.Math.Arithmetc.Sub;
import static CC.ConstL.Typ_Util.Cast;

import static CC.UI.ConsOl.Print_IndX;
import static java.lang.System.out;

@Finishd(Is_Finishd=false)
public interface Gom_ConstL_Editr
		 extends	 ConstL_Editr<NOd,Conectn>,
				 Gom_ConstL
{
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void SL_Gom_Parnt_NOd()
	{
		if(Get_NOd_A()           instanceof NOd A   &&
				   A.Get_Gom_PArnt() instanceof NOd Parnt)
		{	SL_NOd_A(    Parnt);}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void SL_Gom_Child_NOd()
	{
		if(Get_NOd_A()                  instanceof NOd A&&
				   A.Get_Th_Gom_Child() instanceof NOd Child)
		{	SL_NOd_A(           Child);}
	}

	//</editor-fold desc="Parnt">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void StrAtn_NOd_$Parnt()
	{
		if(Get_NOd_A() instanceof NOd NOd)
		{NOd.AlIn_W_GParnt();}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Snap_NOd_$Parnt()
	{
		if(Get_NOd_A() instanceof NOd NOd)
		{NOd.Snap_$Parnt();}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Snap_NOd_A_$B()
	{
		if(Get_NOd_A() instanceof NOd A&&
		   Get_NOd_B() instanceof NOd B)
		{A.UpdAt_LOc(B);}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Snap_NOd_B_$A()
	{
		if(Get_NOd_A() instanceof NOd A&&
		   Get_NOd_B() instanceof NOd B)
		{B.UpdAt_LOc(A);}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void ScAl_NOd_Distnc(double ScAl)
	{
		if(Get_NOd_A() instanceof NOd NOd)
		{	NOd.Get_RL_LOc().ScAl(ScAl);   }
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void ScAl_NOd_Distnc_From(double ScAl,double[] LOc)
	{
		if(Get_NOd_A() instanceof NOd NOd)
		{	NOd.Mov_SlId(Sub(LOc,NOd.Get_LOc_CoP_As_ArA()),ScAl);   }
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Mov_WO_Childrn(double X,double Y,double Z)
	{
		if(Get_NOd_A() instanceof NOd NOd)
		{	NOd.Mov_WO_Childrn(X,Y,Z);   }
	}

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	default void Set_Gom_Parnt(NOd Parnt,
							   NOd Child)
	{
		if(Parnt!=null&&
		   Child!=null)
		{
			if(Parnt.Is_ConstL_Sibling(Child) instanceof ConstL_PArnt Mutual_Parnt)
			{
				Gar_A_BfOr_B(Cast(Mutual_Parnt.Get_Childrn()),Parnt,(RL_LOc_Havr)Child,RL_LOc_Havr::Get_Gom_PArnt);
				RL_LOc_Havr.Sort_By_Parnt(Mutual_Parnt.Get_Childrn());
			}
			Child.Parnt(Parnt);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
		default void Set_Gom_Parnt(Object Parnt,
								   Object Child)
		{
			Set_Gom_Parnt(Gar_NOd(Parnt),
						  Gar_NOd(Child));
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Gom_Parnt_AB()
		{
			Set_Gom_Parnt(Get_NOd_A(),
						  Get_NOd_B());
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Gom_Parnt_BA()
		{
			Set_Gom_Parnt(Get_NOd_B(),
						  Get_NOd_A());
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default void Set_Gom_Parnt()
			{Set_Gom_Parnt_AB();}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	default void Set_Untrand_Gom_Parnt(NOd PArnt,
									   NOd Child)
	{
		if(PArnt!=null&&
		   Child!=null)
		{
			if(PArnt.Is_ConstL_Sibling(Child) instanceof ConstL_PArnt Mutual_PArnt)
			{
				Gar_A_BfOr_B(Cast(Mutual_PArnt.Get_Childrn()),PArnt,(RL_LOc_Havr)Child,RL_LOc_Havr::Get_Gom_PArnt);
				RL_LOc_Havr.Sort_By_Parnt(Mutual_PArnt.Get_Childrn());
			}
			Child.Gom_PArnt_Untrand(PArnt);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
		default void Set_Untrand_Gom_Parnt(Object Parnt,
										   Object Child)
		{
			Set_Untrand_Gom_Parnt(Gar_NOd(Parnt),
								  Gar_NOd(Child));
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Untrand_Gom_Parnt_AB()
		{
			Set_Untrand_Gom_Parnt(Get_NOd_A(),
								  Get_NOd_B());
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Untrand_Gom_Parnt_BA()
		{
			Set_Untrand_Gom_Parnt(Get_NOd_B(),
								  Get_NOd_A());
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default void Set_Untrand_Gom_Parnt()
			{	Set_Untrand_Gom_Parnt_AB();   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	default void Set_Both_Parnt(NOd Parnt,
								NOd Child)
	{
		Set_Gom_Parnt(Parnt,Child);
		Set_ConstL_Parnt(Parnt,Child);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Both_PArnt_AB()
		{
			Set_Both_Parnt(Get_NOd_A(),
						   Get_NOd_B());
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void Set_Both_PArnt_BA()
		{
			Set_Both_Parnt(Get_NOd_B(),
						   Get_NOd_A());
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default void Set_Both_Parnt()
			{Set_Both_PArnt_AB();}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void PRthenogNcIz()
	{
		if(              Get_NOd_A() instanceof NOd Child&&
			Child.Get_ConstL_PArnt() instanceof NOd Parnt)
		{	Child.           Parnt(                 Parnt);   }
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void PRthenogNcIz_Gom()
	{
		if(              Get_NOd_A() instanceof NOd Child&&
			Child.Get_Gom_PArnt() instanceof NOd Parnt)
		{	Child.    ConstL_Parnt(                 Parnt);   }
	}

	//<editor-fold desc="GN">
	// <editor-fold desc="CoP">
	// <editor-fold desc="To">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_NOd_To(NOd NOd,
						   RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
						   String NAm,String DisplA,LOc LOc)
	{
		return New_NOd(Reg_NOd(Gom_Parnt,ConstL_Parnt,
							   NAm,DisplA,NOd.Get_Typ(),LOc));
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd_To(NOd NOd,
							   RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
							   String NAm,LOc LOc)
		{
			return CoP_NOd_To(NOd,
							  Gom_Parnt,ConstL_Parnt,
							  NAm,NAm,LOc);
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd_To(NOd NOd,
							   RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
							   Point1$1<String,String>	   NAm_SOrc,
							   Point1$1<String,String> DisplA_SOrc,
							   LOc LOc)
		{
			return CoP_NOd_To(NOd,
							  Gom_Parnt,ConstL_Parnt,
							  NAm_SOrc.Point1$1(NOd.Get_NAm()),
						   DisplA_SOrc.Point1$1(NOd.Get_DisplAd_NAm()),LOc);
		}
	//</editor-fold desc="To">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_NOd(NOd NOd,
						String NAm,String DisplA,LOc LOc)
	{
		return CoP_NOd_To(NOd,
						  NOd.Get_Gom_PArnt(),NOd.Get_ConstL_PArnt(),
						  NAm,DisplA,LOc);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd(NOd NOd,
							String NAm,LOc LOc)
		{
			return CoP_NOd(NOd,
						   NAm,NAm,LOc);
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd(NOd NOd,Point1$1<String,String>	   NAm_SOrc,
									Point1$1<String,String> DisplA_SOrc,
							LOc LOc)
		{
			return CoP_NOd(NOd,
						   NAm_SOrc.Point1$1(NOd.Get_NAm()),
						DisplA_SOrc.Point1$1(NOd.Get_DisplAd_NAm()),
						   LOc);
		}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_NOd(NOd NOd,
						String NAm,String DisplA)
	{
		return CoP_NOd(NOd,
					   NAm,DisplA,NOd.Get_RL_LOc().CoP());
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd(NOd NOd,
						 String NAm)
		{
			return CoP_NOd(NOd,
						   NAm,NAm,NOd.Get_RL_LOc().CoP());
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd(NOd NOd,Point1$1<String,String>    NAm_SOrc,
									Point1$1<String,String> DisplA_SOrc)
		{
			return CoP_NOd(NOd,
						   NAm_SOrc,DisplA_SOrc,NOd.Get_RL_LOc().CoP());
		}
	// <editor-fold desc="Orphn">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_NOd_Orphn(NOd NOd,
							  String NAm,String DisplA,LOc LOc)
	{
		return CoP_NOd_To(NOd,
					   this,null,
					   NAm,DisplA,LOc);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd_Orphn(NOd NOd,
							   String NAm,LOc LOc)
		{
			return CoP_NOd_Orphn(NOd,
								 NAm,NAm,LOc);
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_NOd_Orphn(NOd NOd,Point1$1<String,String>	 NAm_SOrc,
										  Point1$1<String,String> DisplA_SOrc,LOc LOc)
		{
			return CoP_NOd_Orphn(NOd,NAm_SOrc.Point1$1(NOd.Get_NAm        ()),
								  DisplA_SOrc.Point1$1(NOd.Get_DisplAd_NAm()),
								 LOc);
		}
	//</editor-fold desc="Orphn">
	// <editor-fold desc="Child">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_Child(NOd Child,
						  NOd ConstL_PArnt,RL_LOc_Havr Gom_PArnt,
						  String NAm,String DisplA)
	{
		out.println("Copying descendant w/, name "+QOt(NAm)+", display "+QOt(DisplA)+'.');

		NOd NOd=CoP_NOd_To(Child,
					   Gom_PArnt,    ConstL_PArnt,
				NAm,DisplA,Child.Get_RL_LOc().Get_LOc_CoP());
		CoP_Conectn(       Child.Get_ConstL_PArnt(),Child,ConstL_PArnt,NOd);
		if(ConstL_PArnt!=Gom_PArnt&&
		   Gom_PArnt instanceof NOd Old_Gom_PArnt_NOd&&Child.Get_Gom_PArnt() instanceof NOd New_Gom_PArnt_NOd)
		{	CoP_Conectn(            Old_Gom_PArnt_NOd, Child,                           New_Gom_PArnt_NOd,NOd);   }

		return NOd;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd CoP_Child(NOd Child,
							  NOd ConstL_PArnt,NOd Gom_PArnt)
		{	return CoP_Child(Child,ConstL_PArnt,Gom_PArnt,Child.Get_NAm(),Child.Get_DisplAd_NAm());   }

		/**Parthenogenic.*/
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd CoP_Child(NOd Child,
							  NOd PArnt,
							  String NAm,String DisplA)
		{	return  CoP_Child(    Child,PArnt,PArnt,NAm,DisplA);   }
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default NOd CoP_Child(NOd Child,
								  NOd PArnt)
			{	return  CoP_Child(    Child,PArnt,PArnt,Child.Get_NAm(),Child.Get_DisplAd_NAm());   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void CoP_Childrn(NOd        PArnt,
							 NOd ConstL_PArnt,NOd Gom_PArnt)
	{
		PArnt .FrEch_Child(
			 (Child)->
			 {   CoP_Child(Child,ConstL_PArnt,    Gom_PArnt);   });
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void CoP_Childrn(NOd Child,
								 NOd PArnt)
		{			 CoP_Childrn(    Child,PArnt,PArnt);   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	default NOd CoP_Branch(NOd        Child,
						   NOd ConstL_PArnt,RL_LOc_Havr Gom_PArnt,
						   String NAm,String DisplA)
	{
		NOd                      StM=CoP_Child(Child,ConstL_PArnt,Gom_PArnt,NAm,DisplA);
		CoP_Branch_Childrn(Child,StM);

		return           New_NOd(StM);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
		default NOd CoP_Branch( NOd        Child,
							    NOd ConstL_PArnt,NOd Gom_PArnt)
		{	return CoP_Branch(Child,ConstL_PArnt,Gom_PArnt,Child.Get_NAm(),Child.Get_DisplAd_NAm());   }

		/**Parthenogenic.*/
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_Branch(NOd Child,
							   NOd PArnt,
							   String NAm,String DisplA)
		{	return  CoP_Branch(Child,PArnt,PArnt,NAm,DisplA);   }
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default NOd CoP_Branch(NOd Child,
								   NOd PArnt)
			{	return  CoP_Branch(Child,PArnt,PArnt,Child.Get_NAm(),Child.Get_DisplAd_NAm());   }
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void CoP_Branch_Childrn(NOd Old,
										NOd New)
		{
			Old.FrEch_Child((              GChild)->
							{   CoP_Branch(GChild,New);   });
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_Branch(String NAm)
		{
			out.println("Copying descendant w/, name "+QOt(NAm)+'.');

			return (Get_NOd_A() instanceof NOd A&&
					Get_NOd_B() instanceof NOd B)?CoP_Branch(B,A,NAm,NAm):
												  null;
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default NOd CoP_Branch()
			{
				return (Get_NOd_A() instanceof NOd A)?CoP_Branch(A.Get_NAm()):
													  null;
			}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			default NOd CoP_Branch(Point1$1<String,String> NAm_SOrc)
			{
				out.println("Copying descendant w/, name from source.");

				return  CoP_Branch(                        NAm_SOrc.Point1$1((Get_NOd_A() instanceof NOd A)?A.Get_NAm():
																											MpT));
			}
	//</editor-fold desc="Child">
	//</editor-fold desc="CoP">
	// <editor-fold desc="ApNd">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd ApNd(NOd To,
					 NOd Parnt,String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc,
					 List<?> Conectng)
	{
		NOd New=Reg_NOd(Parnt,NAm,DisplA,Typ_SOrc,LOc_SOrc);
		Conect(Conectng,
			   To,New);

		return New_NOd(New);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd ApNd(NOd To,
						 NOd Parnt,String NAm,Object Typ_SOrc,Object LOc_SOrc,
						 List<?> Conectng)
		{
			return ApNd(To,
						Parnt,NAm,NAm,Typ_SOrc,LOc_SOrc,
						Conectng);
		}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd Mitosis(NOd Parnt,String NAm,Object LOc_SOrc)
	{return New_NOd(Reg_NOd(Parnt,NAm,Parnt.Get_Typ(),LOc_SOrc));}
	// <editor-fold desc="XtNd">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd XtNd_Child(String NAm)
	{
		NOd GChild;
		if(Get_NOd_A() instanceof NOd Child)
		{
			NOd Parnt=Child.Get_ConstL_PArnt();
			GChild=Mitosis(Child,NAm,Child.Get_RL_LOc().CoP());
			if( Parnt!=null)
			{
				Conect_AB(Get_Conectng(Parnt, Child),
									   Child,GChild);
			}
		}
		else
		{
			GChild=null;
		}

		return New_NOd(GChild);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd XtNd_Child(Point1$1<String,String> NAm_SOrc)
		{return XtNd_Child(NAm_SOrc.Point1$1(Get_NOd_A().Get_NAm()));}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd XtNd_Parnt(String NAm)
	{
		NOd Parnt;
		if(					 Get_NOd_A()  instanceof NOd  Child&&
		 Infr_Child_If_AbsNt(Get_NOd_B()) instanceof NOd GChild)
		{
			Parnt=CoP_NOd_Orphn(Child,NAm,NAm,Child.RL_Invrs(GChild));
			Conect_AB(Get_Conectng(Child,GChild),
								   Parnt, Child);
			Child.Both_Parnt(Parnt);
		}
		else
		{
			Parnt=null;
		}

		return New_NOd(Parnt);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd XtNd_Parnt(Point1$1<String,String> NAm_SOrc)
		{return XtNd_Parnt(NAm_SOrc.Point1$1(Get_NOd_A().Get_NAm()));}
	//</editor-fold desc="XtNd">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd MAk_Sibling(RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,NOd Sibling,String NAm,Object LOc_SOrc)
	{	return New_NOd(Reg_NOd(Gom_Parnt,ConstL_Parnt,NAm,Sibling.Get_Typ(),LOc_SOrc));   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd MAk_Sibling(NOd Parnt,NOd Sibling,String NAm,Object LOc_SOrc)
	{return MAk_Sibling(Parnt,Parnt,Sibling,NAm,LOc_SOrc);}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd MAk_Sibling(NOd Sibling,String NAm,Object LOc_SOrc)
		{return MAk_Sibling(Sibling.Get_Gom_PArnt(),Sibling.Get_ConstL_PArnt(),Sibling,NAm,LOc_SOrc);}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd Split(String NAm)
	{
		NOd Sistr;
		if(Get_NOd_A() instanceof NOd Child)
		{
			NOd Parnt=            Child.Get_ConstL_PArnt();
			Sistr    =MAk_Sibling(Child.Get_Gom_PArnt(),Parnt,Child,NAm,Child.Get_RL_LOc().CoP());
			if(Parnt!=null)
			{
				Conect_AB(Get_Conectng(Parnt,Child),
									   Parnt,Sistr);
			}
		}
		else
		{	Sistr=null;   }

		return New_NOd(Sistr);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd Split(Point1$1<String,String> NAm_SOrc)
		{	return Split(NAm_SOrc.Point1$1(Get_NOd_A().Get_NAm()));   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd Split_Branch(String NAm)
	{
		return (Get_NOd_A()        instanceof NOd Child&&
		  Child.Get_ConstL_PArnt() instanceof NOd PArnt)?CoP_Branch(Child,PArnt,Child.Get_Gom_PArnt(),NAm,NAm):
														 null;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd Split_Branch(Point1$1<String,String> NAm_SOrc)
		{	return  Split_Branch(                        NAm_SOrc.Point1$1(Get_NOd_A().Get_NAm()));   }
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default NOd CoP_$New_Parnt(String NAm)
	{
		NOd Sistr;
		if(Get_NOd_B() instanceof NOd Child)
		{
			NOd Parnt=Child.Get_ConstL_PArnt(),A=Get_NOd_A();
			Sistr=ApNd(A,Parnt,NAm,Child.Get_Typ(),Child.Get_RL_LOc().CoP(),Get_Conectng(Parnt,Child));
			if(Parnt!=null)
			{
				Conect_AB(Get_Conectng(Parnt,Child),
						  Parnt,Sistr);
			}
		}
		else
		{
			Sistr=null;
		}

		return New_NOd(Sistr);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default NOd CoP_$New_Parnt(Point1$1<String,String> NAm_SOrc)
		{return CoP_$New_Parnt(NAm_SOrc.Point1$1(Get_NOd_A().Get_NAm()));}
	//<editor-fold desc="Insrt">
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
	default NOd Insrt(NOd Parnt,
					  NOd Mid  ,
					  NOd Child)
	{
		Mid.Insrt(Parnt,Child);
		Rconect_B(Parnt,Child,
				  Mid);

		return null;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
		default NOd Insrt(NOd Mid)
		{
			return Insrt(Get_NOd_A(),
						 Mid		,
						 Get_NOd_B());
		}

		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
		default NOd Insrt(NOd Parnt,NOd Child,
						  String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
		{
//				NOd Mid=Reg_NOd(this,null,
//								NAm,DisplA,Typ_SOrc,LOc_SOrc);

			return null;
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=false)
			default NOd Insrt(String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
			{
				return Insrt(Get_NOd_A(),Get_NOd_B(),
						NAm,DisplA,Typ_SOrc,LOc_SOrc);
			}
	//</editor-fold desc="Insrt">
	//</editor-fold desc="ApNd">
	//</editor-fold desc="GN">
	// <editor-fold desc="Rarang">
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Adopt()
	{
		if(Get_NOd_A() instanceof NOd A&&
		   Get_NOd_B() instanceof NOd B)
		{
			NOd Old_Parnt=B.Get_ConstL_PArnt();
			if(B.Is_PRthenogNc())
			{	B.  Both_Parnt(A);   }
			else
			{	B.ConstL_Parnt(A);   }
			B.FrEch_Conectn((Conectn)->
							{   Conectn.RplAc_NOd(Old_Parnt,A);   });
		}
	}
	//</editor-fold desc="Rarang">

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	boolean MAntAn_SL_Thru_LOd();
}