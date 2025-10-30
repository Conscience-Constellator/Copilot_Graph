package CC.ConstL.Copilot;

/*Ubiq*/
import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$.Point$;
import java.util.*;
import CC.ConstL.*;
import CC.Encycloped.Abs.Org.Syc.TXt.Cond.ChR_Eqls;
import CC.Encycloped.Abs.Org.Syc.TXt.Cond.String_IndX$Bool;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;

import java.io.IOException;
import java.io.FileReader;
import java.io.LineNumberReader;
import java.util.concurrent.atomic.AtomicInteger;
import static CC.ConstL.Conectn_Typ.*;
import static CC.ConstL.NOd.*;
import static CC.ConstL.NOd_Typ.*;
import static CC.ConstL.Util.*;
import static CC.ConstL.Util.Hand_Me_Down;
import static CC.Encycloped.Abs.Org.Syc.TXt.ContXt.PRs_LIn;
import static CC.Encycloped.Abs.Org.Syc.TXt.ContXt.To_LIn_TOkn;
import static CC.Encycloped.Abs.Org.Syc.TXt.Ling.Inherit;
import static CC.Encycloped.Abs.Org.Syc.TXt.Nd.Get_Mid;
import static CC.Encycloped.Abs.Org.Syc.TXt.Num.Prep_DisplAd_Num;
import static CC.Encycloped.Abs.Org.Syc.TXt.TOkn.TOknIzr_W_X.String_Al_WItspAc;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.*;
import static CC.ConstL.Copilot.NOd.*;
import static CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr.Sort_By_Parnt;
import static CC.List.FrEch.FrEch;
import static CC.List.List_X.A_Or_Nul;
import static Util.Map_Util.Ad_If_Som;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.MpT;
import static CC.Encycloped.Abs.Org.Syc.TXt.Cond.String_IndX$Bool.ChR_Eval;
import static Util.Util.*;
import static CC.ConstL.FIl_Util.Set_FIl_TXt;

import static java.lang.System.out;

public interface ConstL_REdItr_Norml<ConstL_Typ extends ConstLAtn<NOd_GNerc_Typ,Conectn_GNerc_Typ>,
									NOd_GNerc_Typ extends NOd,Conectn_GNerc_Typ extends Conectn>
		 extends Graph_REdItr<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ>
{
	//<editor-fold desc="SAv">
	@Finishd(Is_Finishd=true)
	String Wrd_Dlimitr=" ",
		   List_Dlimitr=",",
		   Modulr_SpecfcAtn="-",
		   Dfalt_IndNt    =""  ,
		   Dfalt_IndNt_Lvl="\t",
		   Graft="Graft",
		   Proxy="Proxy";
	static String NXt_IndNt(String IndNt)
	{	return IndNt+Dfalt_IndNt_Lvl;   }
	@Finishd(Is_Finishd=true)
	String Blok_StRt="{",
		   Blok_Nd  ="}",
		   Blok_MpT=
			   Blok_StRt+
			   Blok_Nd  ;
	static void Open(String IndNt,StringBuilder To)
	{	Print_IndNtd_LIn(IndNt,Blok_StRt,To);   }
	static void ClOs(String IndNt,StringBuilder To)
	{	Print_IndNtd_LIn(IndNt,Blok_Nd  ,To);   }
	static void ApNd_MpT_Blok(String IndNt,StringBuilder To)
	{
		To.append(IndNt);
		To.append(Blok_MpT   );
	}
		static void ApNd_MpT_Blok(StringBuilder To)
		{	ApNd_MpT_Blok(Wrd_Dlimitr,To);   }
		static void ApNd_MpT_Blok(String IndNt,boolean Is_New_LIn,StringBuilder To)
		{	ApNd_MpT_Blok((Is_New_LIn)?IndNt:Wrd_Dlimitr,To);   }
	static String Rmov_MpT_Blok(String LIn)
	{	return Shortn(LIn,2).strip();   }
	@Finishd(Is_Finishd=true)
	static void ApNd_Blok_Hedr(String Hedr,String IndNt,StringBuilder To)
	{
		To.append(IndNt);
		To.append(Hedr );
		To.append('\n' );
	}
	@Finishd(Is_Finishd=true)
	static <Typ>Typ ThrO_Invalid_Blok( String Typ,    String LIn)
	{	throw new RuntimeException("Invalid "+Typ+" block: "+QOt(LIn));   }
	String_IndX$Bool Blok_StRt_Scanr=ChR_Eval(new ChR_Eqls('{')),
					   Blok_Nd_Scanr=ChR_Eval(new ChR_Eqls('}')),
						  SpAc_Scanr=ChR_Eval(new ChR_Eqls(' ')),
						   QOt_Scanr=ChR_Eval(new ChR_Eqls('"'));

	// <editor-fold desc="DpNdNC">
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	void SAv_DpNdNC(String DpNdNC,
					String IndNt,StringBuilder To);
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default void SAv_DpNdNCg(List<String> DpNdNCg,
								 String IndNt,StringBuilder To)
		{
			if(DpNdNCg.isEmpty())
			{	Print_IndNtd_LIn(IndNt,Blok_MpT,To);   }
			else
			{
				Open(IndNt,To);

				String IndNt1=NXt_IndNt(IndNt);
				for(    String DpNdNC:DpNdNCg)
				{	SAv_DpNdNC(DpNdNC,IndNt1,To);   }

				ClOs(IndNt,To);
			}
		}
	String DpNdNC_Blok_Hedr="DpNdNC";
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void SAv_DpNdNC_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								 String IndNt,StringBuilder To)
	{
		ApNd_Blok_Hedr(DpNdNC_Blok_Hedr,IndNt,To);

		SAv_DpNdNCg(ContXt.ConstL.Get_DpNdNCg(),IndNt,To);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_DpNdNC_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
									 StringBuilder To)
		{	SAv_DpNdNC_Blok(ContXt,Dfalt_IndNt,To);   }
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int  LOd_DpNdNC(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
													String LIn);
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default  int LOd_DpNdNC_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
																	Scanner Scanr)
		{
			String LIn=Scanr.nextLine().strip();
			if(    LIn.equals(Blok_MpT ))
			{	return 0;   }
			if(   !LIn.equals(Blok_StRt))
			{	ThrO_Invalid_Blok("dependency",LIn);   }

			for(int Totl=0;;)
			{
				LIn=Scanr.nextLine().strip();
				out.println("Reading line in dependency block: "+QOt(LIn));
					 if(          LIn.equals(Blok_Nd))
				{
					ContXt.ConstL.AlienAt();

					return Totl;
				}
				else if(          LIn.isEmpty())
				{	continue;      }

				LOd_DpNdNC(ContXt,LIn);

				Totl+=1;
			}
		}
	//</editor-fold desc="DpNdNc">

	// <editor-fold desc="NOd">
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	void SAv_NOd(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
						  NOd NOd,String IndNt,StringBuilder To);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_NOd(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								   NOd NOd,StringBuilder To)
		{	SAv_NOd(ContXt,NOd,Dfalt_IndNt,To);   }
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	void SAv_Graft(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
							NOd_GNerc_Typ PArnt,NOd_GNerc_Typ NOd,String IndNt,StringBuilder To);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_Graft(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
									 NOd_GNerc_Typ NOd,StringBuilder To)
		{	SAv_NOd(ContXt,NOd,Dfalt_IndNt,To);   }
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_NOdg(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
							  Collection<NOd_GNerc_Typ> NOdg,String IndNt,StringBuilder To)
		{
			for(NOd_GNerc_Typ  NOd:NOdg)
			{	SAv_NOd(ContXt,NOd,IndNt,To);   }
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void SAv_NOdg(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								  Collection<NOd_GNerc_Typ> NOdg,StringBuilder To)
			{	SAv_NOdg(ContXt,NOdg,Dfalt_IndNt,To);   }
	String NOd_Blok_Hedr="NOd";
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void SAv_NOd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
							  Collection<NOd_GNerc_Typ> NOdg,String IndNt,StringBuilder To)
	{
		ContXt.Old_Sibling=null;

		if(!NOdg.isEmpty())
		{
			Print_IndNtd_LIn(IndNt,Blok_StRt,To);

			Sort_By_Parnt((List<NOd_GNerc_Typ>)NOdg);
			SAv_NOdg(ContXt,NOdg,IndNt+Dfalt_IndNt_Lvl,To);

			Print_IndNtd_LIn(IndNt,Blok_Nd  ,To);
		}
		else
		{	Print_IndNtd_LIn(IndNt,Blok_MpT ,To);   }

		ContXt.Old_Sibling=null;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_NOd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								  Collection<NOd_GNerc_Typ> NOdg,StringBuilder To)
		{	SAv_NOd_Blok(ContXt,                  NOdg,Dfalt_IndNt,  To);   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void SAv_NOd_Hedd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								   Collection<NOd_GNerc_Typ> NOdg,String IndNt,StringBuilder To)
	{
		ApNd_Blok_Hedr(NOd_Blok_Hedr,IndNt,To);
		SAv_NOd_Blok  (ContXt,NOdg  ,IndNt,To);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void SAv_NOd_Hedd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
									   Collection<NOd_GNerc_Typ> NOdg,StringBuilder To)
		{	SAv_NOd_Hedd_Blok(ContXt,                            NOdg,  Dfalt_IndNt,To);   }
	//</editor-fold desc="NOd">

	// <editor-fold     desc="Conectn">
	String Conectn_Blok_Hedr="Conectn";
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void SAv_Conectn(Conectn_GNerc_Typ Conectn,
				String IndNt,StringBuilder To)
	{
		To.append(IndNt);
		SpAc.ApNd(To,  To_LIn_TOkn(Conectn.Get_Typ  ().Get_NAm()));
		LIn .ApNd(To,ComprS_Ovrlap(Conectn.Get_NOd_A().Get_ID (),
								   Conectn.Get_NOd_B().Get_ID ()));
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int LOd_Conectn(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,String LIn,
					String[] NOdg);
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default int SAv_Conectng(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
									String IndNt,StringBuilder To)
	{
		int Count=0;
		for(  Conectn_GNerc_Typ Conectn:ContXt.Get_Conectng1())
		{
			if(                 Conectn!=null)
			{
				NOd A          =Conectn.Get_NOd_A      (),
					B          =Conectn.Get_NOd_B      ();
				if(           ( Conectn.    Is_NAtv    ())&&
							  (!Conectn.R_NOds_NAtv    ())&&
							  (!Conectn.RpresNts_Lin_RL())&&
							  (!A.Is_NAtv()))
				{
					SAv_Conectn(Conectn,IndNt,To);

					Count+=1;
				}
			}
		}

		return Count;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int SAv_Conectng(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
														   StringBuilder To)
		{	return  SAv_Conectn_Blok(                         ContXt,Dfalt_IndNt,To);   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default int SAv_Conectn_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
										String IndNt,StringBuilder To)
	{
		ApNd_Blok_Hedr(Conectn_Blok_Hedr,IndNt,To);
		Open(IndNt,To);

		int Count=SAv_Conectng(ContXt,IndNt+Dfalt_IndNt_Lvl,To);

		ClOs(IndNt,To);

		return Count;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int SAv_Conectn_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
									 StringBuilder                          To)
		{	return  SAv_Conectn_Blok(                    ContXt,Dfalt_IndNt,To);   }
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default  int LOd_Conectn_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
										   Scanner Scanr)
		{
			String LIn=Scanr.nextLine().strip();
				 if( LIn.equals(Blok_MpT ))
			{	return 0;   }
			else if(!LIn.equals(Blok_StRt))
			{	ThrO_Invalid_Blok("connection-list",LIn);   }

			int Totl=0;
			String[] NOdg=new String[2];
			while(Scanr.hasNext())
			{
				   LIn=Scanr.nextLine();
				if(LIn.equals(Blok_Nd))
				{	break;   }

				try
				{	Totl+=LOd_Conectn(ContXt,LIn,NOdg);   }
				catch(Exception X)
				{	throw new RuntimeException("Error reading connection @ line: "+QOt(LIn),X);   }
			}

			return Totl;
		}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default int SAv_RL_Conectng(NOd_GNerc_Typ From,
				   String IndNt,StringBuilder  To)
	{
		AtomicInteger Count=new AtomicInteger();

		return Count.get();
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int SAv_RL_Conectng(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
																	   StringBuilder To)
		{	return  SAv_Conectn_Blok(                                     ContXt,Dfalt_IndNt,To);   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default int SAv_RL_Conectn_Blok(NOd_GNerc_Typ From ,List<Conectn_GNerc_Typ> Conectng,
										   String IndNt,          StringBuilder To)
	{
		if(!Conectng.isEmpty())
		{
			Open(IndNt,To);

			String IndNt1=IndNt+Dfalt_IndNt_Lvl;
			FrEch(Conectng,(Conectn)->
						   {
							   To.append(IndNt1);
							   SpAc.ApNd(To,To_LIn_TOkn(Conectn.Get_Typ().Get_NAm()));
							   LIn .ApNd(To,RIt_RL_ID(From.Get_ID(),
									   Conectn.Get_NOd_B().Get_ID()));
						   });

			ClOs(IndNt,To);
		}
		else
		{
			ApNd_MpT_Blok(IndNt,To);
			LIn.ApNd(To);
		}

		return Conectng.size();
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int SAv_RL_Conectn_Blok(NOd_GNerc_Typ From,List<Conectn_GNerc_Typ> Conectng,
																  StringBuilder To)
		{	return  SAv_RL_Conectn_Blok(From,Conectng,Dfalt_IndNt,To);   }

		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int SAv_RL_Conectn_Blok(NOd_GNerc_Typ From,
										 String IndNt,StringBuilder  To)
		{	return  SAv_RL_Conectn_Blok(From,(List<Conectn_GNerc_Typ>)From.Get_Conectng_From(),IndNt,To);   }
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default int SAv_RL_Conectn_Blok(NOd_GNerc_Typ From,
											 StringBuilder  To)
			{	return  SAv_RL_Conectn_Blok(From,Dfalt_IndNt,To);   }
	default int LOd_RL_Conectn(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,NOd From,String LIn)
	{
//		out.println(LIn);
		LIn=		LIn.strip  ();
		if(			LIn.isEmpty())
		{	return 0;   }

		AtomicInteger IndX=new AtomicInteger();
		List<String>  TOkng=String_Al_WItspAc.TOknIz(LIn,IndX);
//		out.println(  TOkng);

		String      Typ_TOkn=PRs_LIn(       TOkng.get(0));
		Conectn_Typ Typ=Gar_Conectn_Typ(Typ_TOkn);//,
//										ContXt.GParnt$Parnt		,
//										ContXt.Parnt$Old_Sibling);
		String RL_ID=TOkng.get(1);
		int	   TOkn_Num=TOkng.size();
		switch(TOkn_Num)
		{
			case 2->
			{}
			case 3->
			{	RL_ID+=TOkng.get(2);   }
			default->
			{	throw new RuntimeException("Unhandlable token #: "+TOkn_Num);   }
		}
		ContXt.Ad_Post_Conectn(Typ,From,REd_RL_ID(From.Get_ID(),RL_ID));
//			   ConstL.Reg_Conectn(Typ,
//								  From,ContXt.ConstL.Gar_NOd(REd_RL_ID(From.Get_ID(),RL_ID)));

		return 1;
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default  int LOd_RL_Conectn_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,NOd_GNerc_Typ From,
											  Scanner Scanr)
		{
			String   LIn=Scanr.nextLine().strip();
				 if( LIn.equals(Blok_MpT ))
			{	return 0;   }
			else if(!LIn.equals(Blok_StRt))
			{	ThrO_Invalid_Blok("relative-connection-list",LIn);   }

			int Totl=0;
			while(Scanr.hasNext())
			{
				   LIn=Scanr.nextLine().strip();
				if(LIn.equals(Blok_Nd))
				{	break;   }

				try
				{	Totl+=LOd_RL_Conectn(ContXt,From,LIn);   }
				catch(Exception X)
				{	throw new RuntimeException("Error reading relative connection @ line: "+QOt(LIn),X);   }
			}

			return Totl;
		}
	//</editor-fold desc="Conectn">

	// <editor-fold desc="ConstL">
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default String Stringfy_Graph(ConstL_Typ Editr,StringBuilder To)
	{
		String IndNt =MpT,
			   IndNt1=IndNt+Dfalt_IndNt_Lvl;
		REdIt_ContXt ContXt=new REdIt_ContXt(Editr);

		SAv_DpNdNC_Blok(ContXt,To);

		ApNd_Blok_Hedr(NOd_Blok_Hedr,IndNt,To);
		Open(IndNt,To);

		ContXt.ConstL.FrEch_DsNdnt((Point$<NOd_GNerc_Typ>)(NOd)->
								  {
									  if(NOd.Is_NAtv())
									  {
										  NOd_GNerc_Typ PArnt=(NOd_GNerc_Typ)NOd.Get_ConstL_PArnt();
											   if(      PArnt==null)
										  {   SAv_NOd  (ContXt,      NOd,IndNt1,To);   }
										  else if(     !PArnt.Is_NAtv())
										  {   SAv_Graft(ContXt,PArnt,NOd,IndNt1,To);   }
									  }
								  });

		ClOs(IndNt,To);

//		ApNd_Blok_Hedr("DpNdnt_NOd",IndNt,To);

		SAv_Conectn_Blok(ContXt,IndNt,To);

		return To.toString();
	}
	default void SAv_Graph(ConstL_Typ Editr,String URL)
	{
		Editr.Init_SAv(URL);

		try
		{	Set_FIl_TXt(URL,Stringfy_Graph(Editr));   }
		catch(IOException X)
		{	throw new RuntimeException(X);   }

		Editr.FInlIz_SAv(URL);
	}
	//</editor-fold desc="ConstL">
	//</editor-fold>
	// <editor-fold desc="LOd">
	@Finishd(Is_Finishd=true)
	static void Handl_Suspect_ID_DisplA(String ID,String DisplA)
	{
		if(ID.charAt(0)=='.')
		{
			if(DisplA.equals(Get_Mid(ID,1,0)))
			{
				out.println("Suspect ID/DisplA pair: "+QOt(ID)+Modulr_SpecfcAtn+QOt(DisplA));
			}
		}
	}
	static RL_LOc_Havr Get_Gom_Parnt(Gom_ConstL_Editr Editr)
	{
		return null;
	}
	int LOd_NOd(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
				Scanner Scanr,String LIn);
		default int LOd_NOd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,
								 Scanner	   Scanr)
		{
			String LIn=Scanr.nextLine().strip();
			if(    LIn.equals(Blok_MpT ))
			{	return 0;   }
			if(   !LIn.equals(Blok_StRt))
			{	 ThrO_Invalid_Blok("node-list",LIn);   }

			for(int Totl=0;;)
			{
				LIn=Scanr.nextLine().strip();

				if(LIn.equals(Blok_Nd))
				{	return Totl;   }
				else if(LIn.isEmpty())
				{	continue;      }

				Totl+=LOd_NOd(ContXt,Scanr,LIn);
			}
		}
//	public int PRs_Blok(Scanner Scanr,N)
//	{
//		switch()
//	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void LOd_Hedd_Blok(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,String Hedr,Scanner Scanr)
	{
//		out.println("Began reading "+Hedr+" block...");

		switch(Hedr)
		{
			case     NOd_Blok_Hedr->    LOd_NOd_Blok(ContXt,Scanr);
			case Conectn_Blok_Hedr->LOd_Conectn_Blok(ContXt,Scanr);
//			case "Ribn"           ->  LOd_Ribon_Blok(ContXt,Scanr);
			case  DpNdNC_Blok_Hedr-> LOd_DpNdNC_Blok(ContXt,Scanr);
			default               ->throw new RuntimeException("Unreadable block header: "+QOt(Hedr));
		}

//		out.println(" Done reading "+Hedr+" block."  );
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void LOd_Hedd_Blokg(REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt,Scanner Scanr)
		{
			for(String LIn;
				Scanr.hasNext();)
			{
				LIn=Scanr.nextLine().strip();

				if(!LIn.isEmpty())
				{	LOd_Hedd_Blok(ContXt,LIn,Scanr);   }
			}
		}
	default void Init_Gom_Lin(ConstL_Typ Editr,Map<String,String> Gom_TrE)
	{
		for(String Child_ID:Gom_TrE.keySet())
		{
			String Parnt_ID=Gom_TrE.get(Child_ID);
			NOd    Child,               Parnt;
				   Child=Editr.Gar_NOd( Child_ID);
				   Parnt=Editr.Gar_NOd( Parnt_ID);
			try
			{	Child.Gom_PArnt_Untrand( Parnt);   }
			catch(Exception X)
			{
				throw new RuntimeException("Error geom parenting "+ParIs(QOt(Parnt_ID),Parnt)+'→'+
																   ParIs(QOt(Child_ID),Child),X);
			}
		}
	}
	default void FInlIz_Conectng(ConstL_Typ Editr,List<Object[]> Conectng)
	{
		for(Object[] Conectn:Conectng)
		{
			Object A_SOrc=Conectn[1],
				   B_SOrc=Conectn[2];
			NOd    A     =Editr.Gar_NOd(A_SOrc),
				   B     =Editr.Gar_NOd(B_SOrc);
			try
			{	Editr.Reg_Conectn(Conectn[0],A,B);   }
			catch(Exception X)
			{
				throw new RuntimeException("Error connecting "+ParIs(QOt(A_SOrc),A)+'→'+
															   ParIs(QOt(B_SOrc),B),X);
			}
		}
	}
	default void LOd_Graph(ConstL_Typ Editr,String URL)
	{
		Editr.Init_LOd(URL);

		if(URL==null)
		{	return;   }
		try
		{
			LineNumberReader LIn_REdr=new LineNumberReader(new FileReader(URL));
			Scanner Scanr=new Scanner(LIn_REdr);
			REdIt_ContXt<ConstL_Typ,NOd_GNerc_Typ,Conectn_GNerc_Typ> ContXt=new REdIt_ContXt<>(Editr);

			try
			{	LOd_Hedd_Blokg (      ContXt,Scanr);   }
			catch(Exception X)
			{	new RuntimeException("Error @ line: "+LIn_REdr.getLineNumber(),X).printStackTrace();   }
			try
			{	Init_Gom_Lin   (Editr,ContXt.Gom_TrE);   }
			catch(Exception X)
			{	new RuntimeException("Error applying geom lineage.",X).printStackTrace();   }
			try
			{	FInlIz_Conectng(Editr,ContXt.Post_Conectng);   }
			catch(Exception X)
			{	new RuntimeException("Error post-connecting.",X).printStackTrace();   }
			Scanr   .close();
			LIn_REdr.close();
		}
		catch(Exception X)
		{	X.printStackTrace();   }

		Editr.FInlIz_LOd(URL);
	}
	//</editor-fold>

	Graph_REdItr<Gom_ConstL,NOd,Conectn> Dfalt_Graph_REdItr=new ConstL_REdItr_Norml<Gom_ConstL,NOd,Conectn>()
	{
		// <editor-fold desc="DpNdNC">
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void SAv_DpNdNC(String DpNdNC,
							   String IndNt,StringBuilder To)
		{	Print_IndNtd_LIn(IndNt,DpNdNC,To);   }
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public  int LOd_DpNdNC(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
															String LIn)
		{
			Gom_ConstL ConstL=ContXt.ConstL;
			if(!LIn.isEmpty()&&
					  !ConstL.Is_DpNdNC_LOdd(LIn))
			{
					   ConstL.   Get_DpNdNCg().add(            LIn);
					   ConstL.Get_Is_DpNdNC_LOdd_Flagg().put(  LIn,true);
					   ConstL.Ad_ConstL  (                     LIn);

				return 1;
			}
			else
			{	return 0;   }
		}
		//</editor-fold desc="DpNdNC">

		// <editor-fold desc="SAv">
		//</editor-fold>
		// <editor-fold desc="LOd">
		public static final String UnDfInd="undefined";
		@Finishd(Is_Finishd=true)
		public static String NAm_NOd$String(Object ID,Object DisplA)
		{
			return (Objects.equals(ID,DisplA))?"ID="+ID+",DisplA="+DisplA:
											  "NAm="+ID;
		}
		@Finishd(Is_Finishd=true)
		public static String NOd_Data$String(Object ID,Object DisplA,Object Typ,Object LOc,Object Parnt$,Object Parnt$_Dr)
		{
			return NAm_NOd$String(ID,DisplA)+",Typ="+Typ+",LOc="+LOc+
				   ",Parnt$="+Parnt$+"Parnt$_Dr="+Parnt$_Dr;
		}
		// <editor-fold desc="Drd_Conectng">
		@Finishd(Is_Finishd=true)
		public static int REd_Drd_Conectng(int IndX,int Nd,List<String> TOkng,
																			  List<Conectn_Typ> Typg        ,List<Boolean> Drg)
		{
			int StRt=IndX;
			for(;IndX<Nd
				;IndX+=2)
			{
				String TOkn=TOkng.get(IndX);
//					out.println("Potential connection="+QOt(TOkn));

					 if(Is_Conectn_From_PArnt_TOkn(TOkn))
				{
					Typg.add(Get_Conectn_Typ_QOtd(TOkng.get(IndX+1)));
					 Drg.add(false);
				}
				else if(Is_Conectn_From_Child_TOkn(TOkn))
				{
					Typg.add(Get_Conectn_Typ_QOtd(TOkng.get(IndX+1)));
					 Drg.add(true );
				}
				else
				{	break;   }

//				out.println("Geom lineage connection.");
			}

//			out.println("Geom lineage connection: "+((IndX-StRt)/2));
			return IndX;
		}
			@Finishd(Is_Finishd=true)
			public static int REd_Drd_Conectng(int IndX,List<String> TOkng,
																		   List<Conectn_Typ> Typg        ,List<Boolean> Drg)
			{	return REd_Drd_Conectng(IndX,TOkng.size(),TOkng,Typg,Drg);   }
		@Finishd(Is_Finishd=true)
		public static int REd_Drd_Conectng(int IndX,int Nd,List<String> TOkng,List<Conectn>     GPArnt$PArnt,List<Conectn> PArnt$Old_Sibling,
																			  List<Conectn_Typ> Typg        ,List<Boolean> Drg)
		{
			for(;IndX<Nd
				;IndX+=2)
			{
				String TOkn=TOkng.get(IndX);
//					out.println("Potential connection="+QOt(TOkn));

					 if(Is_Conectn_From_PArnt_TOkn(TOkn))
				{
//					try
//					{
						Typg.add(Get_Conectn_Typ_PRsd(TOkng.get(IndX+1),A_Or_Nul(GPArnt$PArnt)));
						 Drg.add(false);
//					}
//					catch(Exception e)
//					{	throw new RuntimeException("TOkbn"+TOkn,e);   }
				}
				else if(Is_Conectn_From_Child_TOkn(TOkn))
				{
					Typg.add(Get_Conectn_Typ_PRsd(TOkng.get(IndX+1),A_Or_Nul(GPArnt$PArnt)));
					 Drg.add(true );
				}
				else
				{	break;   }
			}

			return IndX;
		}
			@Finishd(Is_Finishd=true)
			public static int REd_Drd_Conectng(int IndX,List<String> TOkng,List<Conectn>     GPArnt$PArnt,List<Conectn> PArnt$Old_Sibling,
																		   List<Conectn_Typ> Typg        ,List<Boolean> Drg)
			{	return REd_Drd_Conectng(IndX,TOkng.size(),TOkng,GPArnt$PArnt,PArnt$Old_Sibling,Typg,Drg);   }
		//</editor-fold desc="Drd_Conectng">
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public int SAv_DpNdntg(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
								 NOd NOd,List<NOd> Childrn,List<Conectn> Conectng,String IndNt,StringBuilder To)
		{
			// <editor-fold desc="Child">
//			out.println(Arrays.toString( Childrn.toArray()));
			boolean Has_Childrn=!Childrn.isEmpty();
			if(     Has_Childrn)
			{
				LIn.ApNd(To);
				SAv_NOd_Blok(ContXt,Childrn,IndNt,To);
			}
			else
			{	ApNd_MpT_Blok(To);   }
			ContXt.Old_Sibling=NOd;
			//</editor-fold desc="Child">
			// <editor-fold desc="Conectn-from">
//			out.println(Arrays.toString(Conectng.toArray()));
			boolean Has_Conectng=!Conectng.isEmpty();
			if(     Has_Conectng)
			{
				if(!Has_Childrn)
				{	LIn.ApNd(To);   }
				SAv_RL_Conectn_Blok(NOd,Conectng,IndNt,To);
			}
			else
			{
				ApNd_MpT_Blok(IndNt,Has_Childrn,To);
				LIn.ApNd(To);
			}
			//</editor-fold desc="Conectn-from">

			return Childrn.size();
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			public int SAv_DpNdntg(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
									 NOd NOd,String IndNt,StringBuilder To)
			{	return SAv_DpNdntg(ContXt,NOd,NOd.Get_Childrn(),NOd.Get_LOclIzbl_Conectng_From(),IndNt,To);   }
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void SAv_NOd(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
							  NOd NOd,String IndNt,StringBuilder To)
		{
			NOd ConstL_PArnt=NOd.Get_ConstL_PArnt(),
				 Old_Sibling=ContXt.Old_Sibling;
//			out.println(ConstL_PArnt+','+NOd));

			To.append(IndNt);

			NOd.FrEch_Conectn((Conectn)->
							  {
								  To.append(        Get_Dr_From_Child(Conectn,ConstL_PArnt));
								  To.append(Wrd_Dlimitr);
								  To.append(To_LIn_TOkn(Conectn.Get_Typ  ().Get_NAm()));
								  To.append(Wrd_Dlimitr);
							  },
							  ConstL_PArnt);

			String  ID=NOd.Get_ID(),
				   Typ=NOd.Get_Typ().Get_NAm(),
				DisplA=NOd.Get_DisplAd_NAm  ();
			LOc RL_LOc=NOd.Get_RL_LOc();
				String X=Prep_DisplAd_Num(RL_LOc.Get_COrd(0)),
					   Y=Prep_DisplAd_Num(RL_LOc.Get_COrd(1)),
					   Z=Prep_DisplAd_Num(RL_LOc.Get_COrd(2)),
				   LOc=X+List_Dlimitr+
					   Y+List_Dlimitr+
					   Z;
			if(ConstL_PArnt!=null)
			{
				ID =NOd.Get_NAm();
				Typ=				   (Typ.equals(
					ConstL_PArnt.   Get_Typ().Get_NAm()))?
					Inherit:
					(Old_Sibling!=null&&Typ.equals(
					 Old_Sibling.	Get_Typ().Get_NAm()))?
					Hand_Me_Down:
					To_LIn_TOkn(Typ);
				LOc=(RL_LOc==ConstL_PArnt.Get_RL_LOc())?
					Inherit:
						LOc;
			}
			else
			{
				Typ=(Old_Sibling!=null&&Typ.equals(
					 Old_Sibling.   Get_Typ().Get_NAm()))?Hand_Me_Down:
												   To_LIn_TOkn(Typ);
			}

//			out.println("Saving "+ID);
			To.append(To_LIn_TOkn(ID));
			if(!ID.equals(DisplA))
			{
				To.append(Modulr_SpecfcAtn);
				SpAc.ApNd(To,To_LIn_TOkn(DisplA));
			}
			else
			{	SpAc.ApNd(To);   }
			 SpAc.ApNd(To,Typ);

			To.append(LOc);
			if(NOd.Get_Gom_PArnt() instanceof NOd Gom_PArnt&&
					ConstL_PArnt   !=             Gom_PArnt)
			{

				To.append(Wrd_Dlimitr);
				To.append(Modulr_SpecfcAtn);
				To.append(Wrd_Dlimitr);
				To.append(RIt_RL_ID(NOd.Get_ID(),
							  Gom_PArnt.Get_ID()));

				NOd.FrEch_Conectn((Conectn)->
								  {
									  if(Conectn.RpresNts_ConstL_Lin_RL_W(ConstL_PArnt))
									  {
//										  out.println("Geom lineage connection.");

										  To.append(Wrd_Dlimitr);
										  To.append(Get_Dr_From_Child(Conectn,Gom_PArnt));
										  To.append(Wrd_Dlimitr);
										  To.append(      To_LIn_TOkn(Conectn.Get_Typ  ().Get_NAm()));
									  }
								  },
								  Gom_PArnt);
			}

			SAv_DpNdntg(ContXt,NOd,IndNt,To);
		}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void SAv_Graft(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
							  NOd PArnt,NOd NOd,String IndNt,StringBuilder To)
		{
			To.append(IndNt);

			String                     ID=PArnt.Get_ID();
//			out.println("Grafting to "+ID);
			To.append(Graft);
			To.append(Wrd_Dlimitr);
			To.append(     To_LIn_TOkn(ID));

			SAv_DpNdntg(ContXt,PArnt,new ArrayList<>(Collections.singleton(NOd)),new ArrayList<>(),IndNt,To);
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public int LOd_DpNdntg(REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
			NOd ConstL_PArnt,String Gom_PArnt_ID,NOd NOd,
			boolean REd_Childrn,List<Conectn> ConstL_PArnt$,List<Conectn> Gom_PArnt$,boolean REd_Conectng,
			Scanner Scanr)
		{
			int NOd_Num=0;
			if(REd_Childrn )
			{
				List<Conectn> ConstL_GPArnt$PArnt=ContXt.ConstL_GPArnt$PArnt,
								 Gom_GPArnt$PArnt=ContXt.   Gom_GPArnt$PArnt;
				try
				{
					/*Setting prior-node context for next clutch.*/
					ContXt.ConstL_PArnt=NOd            ;
					ContXt.Old_Sibling =null           ;
					ContXt.ConstL_GPArnt$PArnt=ConstL_PArnt$      ;
					ContXt.   Gom_GPArnt$PArnt=   Gom_PArnt$      ;

					NOd_Num+=LOd_NOd_Blok(ContXt,Scanr);

					/*Reverting prior-node context.*/
					ContXt.ConstL_PArnt       =ConstL_PArnt   ;
//					ContXt.   Gom_PArnt       =   Gom_PArnt   ;
					ContXt.ConstL_GPArnt$PArnt=ConstL_GPArnt$PArnt;
					ContXt.   Gom_GPArnt$PArnt=   Gom_GPArnt$PArnt;
				}
				catch(Exception X)
				{	throw new RuntimeException("Error loading children."        ,X);   }
			}
			/*Remembering context of this node, as old-sibling to any subsequent 1.*/
			ContXt.             Old_Sibling=NOd;
			ContXt.ConstL_PArnt$Old_Sibling=ConstL_PArnt$;
			ContXt.   Gom_PArnt$Old_Sibling=   Gom_PArnt$;
			try
			{
				if(REd_Conectng)
				{	LOd_RL_Conectn_Blok(ContXt,NOd,Scanr);   }
			}
			catch(Exception X)
			{	throw new RuntimeException("Error loading connections-from.",X);   }

			return NOd_Num;
		}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public int LOd_NOd    (REdIt_ContXt<Gom_ConstL,NOd,Conectn> ContXt,
							   Scanner Scanr,String LIn)
		{
//			out.println("Reading "+QOt(LIn));

			NOd ConstL_PArnt				=ContXt.ConstL_PArnt,
				 Old_Sibling				=ContXt.Old_Sibling       ;
			List<Conectn> ConstL_GPArnt$PArnt      =ContXt.ConstL_GPArnt$PArnt,
						   ConstL_PArnt$Old_Sibling=ContXt. ConstL_PArnt$Old_Sibling;
//			if(ConstL_GPArnt$PArnt!=null)
//			{	throw new RuntimeException(LIn);   }
			Gom_ConstL Editr=ContXt.ConstL;
//			out.println("ConstL_PArnt: "+ConstL_PArnt+", "+"Old_Sibling: "+Old_Sibling);

			//< editor-fold desc="Handl_MpT_Blokg">
			boolean REd_Childrn =true;
			if( LIn.endsWith(Blok_MpT))
			{
				LIn=Rmov_MpT_Blok(LIn);
				REd_Childrn =false;
			}
			boolean REd_Conectng=true;
			if( LIn.endsWith(Blok_MpT))
			{
				LIn=Rmov_MpT_Blok(LIn);
				REd_Conectng=false;
			}
			//</editor-fold>

			List<String> TOkng=String_Al_WItspAc.TOknIz(LIn);
			/*For testing tokenization.*/
//			 out.println(TOkng);
			int   TOkn_Num=TOkng.size(),
			   Nd=TOkn_Num,
			 IndX=0;

			String Gom_PArnt_ID;
			List<Conectn_Typ> ConstL_Conectn_Typg=ContXt.ConstL_Conectn_Typg,
								 Gom_Conectn_Typg=ContXt.   Gom_Conectn_Typg;
			List<Boolean	> ConstL_Conectn_Drg =ContXt.ConstL_Conectn_Drg,
								 Gom_Conectn_Drg =ContXt.   Gom_Conectn_Drg;
			String ID=null,
			   Ful_ID=null,
			   DisplA=null;
			NOd_Typ Typ=null;
			LOc		LOc=null;
			NOd		NOd=null;
			NOd_Get:
			{
				try
				{
					String TOkn=TOkng.get(IndX   )/*ID, parent connection, or graft.*/;
										  IndX+=1;

					if(TOkn.equals(Graft))
					{
//						out.println("Graft.");

						TOkn=TOkng.get(IndX)  ;
									   IndX+=1;
						NOd=Editr.Gar_NOd(PRs_LIn(TOkn));
							ConstL_PArnt=NOd.Get_ConstL_PArnt();
							   Gom_PArnt_ID=ConstL_PArnt.Get_ID();

						break NOd_Get;
					}

					/*
					if(TOkn.equals(Proxy))
					{
//						out.println("Proxy.");

						TOkn=TOkng.get(IndX)  ;
									   IndX+=1;
						NOd=Editr.Gar_NOd(PRs_String(TOkn));

						break NOd_Get;
					}/**/

					IndX=REd_Drd_Conectng(IndX-1,TOkng,ConstL_GPArnt$PArnt,ConstL_PArnt$Old_Sibling,
															  ConstL_Conectn_Typg,ConstL_Conectn_Drg);

					TOkn=TOkng.get(IndX);
								   IndX+=1;
						ID=PRs_LIn(TOkn);
//						out.println("ID="+ID);
					Ful_ID=AsMbl_ID(ConstL_PArnt,ID);
					if(Editr.Get_NOd(Ful_ID) instanceof NOd Crnt_NOd)
					{
						NOd=Crnt_NOd;
						Gom_PArnt_ID=ConstL_PArnt.Get_ID();

						break NOd_Get;
					}

					TOkn=TOkng.get(IndX   )/*Type, or display!=name.*/;
								   IndX+=1;
					if(TOkn.equals(Modulr_SpecfcAtn))
					{
						DisplA=PRs_LIn(TOkng.get(IndX));
												 IndX+=1;
						  TOkn=		   TOkng.get(IndX);
												 IndX+=1;
					}
					else
					{	DisplA=ID;   }
					Handl_Suspect_ID_DisplA(Ful_ID,DisplA);

					Typ=Get_NOd_Typ_PRsd(TOkn,ConstL_PArnt,Old_Sibling);
//					out.println("Typ: "+Typ+", from, "+TOkn);

					LOc=Get_LOc			(TOkng.get(IndX),ConstL_PArnt);
												   IndX+=1;

					//< editor-fold desc="Gom_PArnt">
					if(IndX<TOkn_Num)
					{
						TOkn=TOkng.get(IndX  );
									   IndX+=1;
						if(TOkn.equals(Modulr_SpecfcAtn))
						{
//							out.println("Parents geom!=node");

							String RL_ID;
							TOkn=TOkng.get(IndX  );
										   IndX+=1;
							RL_ID=TOkn;
							if(Looks_LIk_StMwrd(TOkn))
							{
								if(IndX<TOkn_Num)
								{
									TOkn=TOkng.get(IndX);
//									out.println("Branchward: "+TOkn);
									RL_ID+=					   TOkn;
												   IndX+=1;
								}
							}
							Gom_PArnt_ID=REd_RL_ID(Ful_ID,
													RL_ID);
						}
						else
						{	Gom_PArnt_ID=null;   }

						IndX=REd_Drd_Conectng(IndX,TOkng,
														 Gom_Conectn_Typg,Gom_Conectn_Drg);
					}
					else
					{
//						out.println("Parthenogenetic");

						Gom_PArnt_ID=(ConstL_PArnt!=null)?
									  ConstL_PArnt.Get_ID():
													null;
					}
//					out.println(Gom_PArnt);
					Ad_If_Som(ContXt.Gom_TrE,Ful_ID,Gom_PArnt_ID);
					//</editor-fold desc="Gom_PArnt>
				}
				catch(RuntimeException X)
				{
					throw new RuntimeException("Error reading "+Nth_Err(IndX,"token",TOkng)+
					   ", line: "+QOt(LIn)+
					   ", fields: "+NOd_Data$String(ID,DisplA,Typ,LOc,ConstL_Conectn_Typg,ConstL_Conectn_Drg),X);
				}

				try
				{
					NOd=Editr.Reg_NOd(Editr,ConstL_PArnt,
									   ID,DisplA,Typ,LOc);
				}
				catch(Exception X)
				{
					throw new RuntimeException("Error making node, after parsing "+QOt(LIn)+
					 ", fields: "+NOd_Data$String(ID,DisplA,Typ,LOc,ConstL_Conectn_Typg,ConstL_Conectn_Drg)+'.',X);
				}
			}

			List<Conectn> ConstL_PArnt$=ContXt.Get_Conectng1(),
							 Gom_PArnt$=ContXt.Get_Conectng2();
//			  out.println(ConstL_PArnt$);
			try
			{
				Editr.Reg_Drd_Conectng(ConstL_PArnt,NOd,
									   ConstL_Conectn_Typg,
									   ConstL_Conectn_Drg );
			}
			catch(Exception X)
			{
				throw new RuntimeException("Error connecting "+QOt(ConstL_PArnt)+'→'+
															   QOt(NOd)+
				 ", after parsing "+QOt(LIn)+", fields: "+NOd_Data$String(ID,DisplA,Typ,LOc,ConstL_Conectn_Typg,ConstL_Conectn_Drg)+'.',X);
			}
			try
			{
				ContXt.Reg_Drd_Conectng(Gom_PArnt_ID,NOd,
										Gom_Conectn_Typg,
										Gom_Conectn_Drg );
			}
			catch(Exception X)
			{
				throw new RuntimeException("Error connecting "+QOt(Gom_PArnt_ID)+'→'+
															   QOt(NOd)+
				 ", after parsing "+QOt(LIn)+", fields: "+NOd_Data$String(ID,DisplA,Typ,LOc,Gom_Conectn_Typg,Gom_Conectn_Drg)+'.',X);
			}

			return LOd_DpNdntg(ContXt,ConstL_PArnt,Gom_PArnt_ID,NOd,
				REd_Childrn,ConstL_PArnt$,Gom_PArnt$,REd_Conectng,Scanr);
		}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public int LOd_Conectn(REdIt_ContXt ContXt,String LIn,
							   String[] NOdg)
		{
//			out.println(LIn);
			LIn=		LIn.strip  ();
			if(			LIn.isEmpty())
			{	return 0;   }

			AtomicInteger IndX=new AtomicInteger();
			List<String>  TOkng=PRs_(LIn,IndX);
//			out.println(  TOkng);

			Conectn_Typ Typ=Gar_Conectn_Typ(TOkng.get(0));//,
//											ContXt.GParnt$Parnt		,
//											ContXt.Parnt$Old_Sibling);
			String A,B;
			int	   TOkn_Num=TOkng.size();
			switch(TOkn_Num)
			{
				case 3->
				{
					A=TOkng.get(1);
					B=TOkng.get(2);
				}
				case 5->
				{
	//				DcomprS_Ovrlap(TOkng.get(1),NOdg);
					String Prefx=TOkng.get(1),
							Sufx=TOkng.get(4);
						 A=Prefx+TOkng.get(2)+Sufx;
						 B=Prefx+TOkng.get(3)+Sufx;
				}
				case 4->
				{
					String Prefx=TOkng.get(1);
						 A=Prefx+TOkng.get(2);
						 B=Prefx+TOkng.get(3);
				}
				default->
				{	throw new RuntimeException("Unhandlable token #: "+TOkn_Num);   }
			}
			ContXt.ConstL.Reg_Conectn(Typ,
									  A,B);

			return 1;
		}
		//</editor-fold>
	};
}
