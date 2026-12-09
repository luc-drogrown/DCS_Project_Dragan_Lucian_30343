package FuzzyUVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.*;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Lane2 {
    public static void main(String[] args) throws FileNotFoundException {
        //Main petri net declaration for Lane 1
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Main Petri Lane 2";
        pn.NetworkPort = 1082;

        //FLRS operations
        FLRS flrs_move= new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),new FV(FZ.PL));
        FLRS flrs_plus = new FLRS(  new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM),new FV(FZ.ZR),
                                    new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),new FV(FZ.PM),
                                    new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),new FV(FZ.PL),
                                    new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),new FV(FZ.PL),
                                    new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),new FV(FZ.PL));

        // =================================================================
        // PART 1: ENTRANCE LANE PLACES
        // =================================================================
        //Input place from roundabout
        DataFuzzy p_r = new DataFuzzy();
        p_r.SetName("P_R");
        pn.PlaceList.add(p_r);

        //Input place from AlleyST
        DataFuzzy p_st = new DataFuzzy();
        p_st.SetName("P_st");
        pn.PlaceList.add(p_st);

        //lane places
        DataFuzzy p_l = new DataFuzzy();
        p_l.SetName("P_l");
        pn.PlaceList.add(p_l);

        //lane 2 place
        DataFuzzy p_l2 = new DataFuzzy();
        p_l2.SetName("P_l2");
        pn.PlaceList.add(p_l2);

        //Controller place
        DataFuzzy p_tl = new DataFuzzy();
        p_tl.SetName("P_TL");
        //p_tl.SetValue(new Fuzzy(0.0F));
        pn.PlaceList.add(p_tl);

        //Green place
        DataFuzzy green = new DataFuzzy();
        green.SetName("Green");
        green.SetValue(new Fuzzy(0.0F));
        pn.ConstantPlaceList.add(green);

        //Output place to intersection
        DataTransfer p_o = new DataTransfer();
        p_o.SetName("Pout");
        p_o.Value = new TransferOperation("localhost","1080","P_i2");
        pn.PlaceList.add(p_o);

        DataTransfer f2 = new DataTransfer();
        f2.SetName("F2");
        f2.Value = new TransferOperation("localhost", "1088", "F2");
        pn.PlaceList.add(f2);

        // =================================================================
        // PART 2: EXIT LANE PLACES
        // =================================================================
        DataFuzzy p_e_i2 = new DataFuzzy();
        p_e_i2.SetName("P_e_i2");
        pn.PlaceList.add(p_e_i2);

        DataTransfer p_end2 = new DataTransfer();
        p_end2.SetName("P_End2");
        p_end2.Value = new TransferOperation("localhost", "1085", "P_i1");
        pn.PlaceList.add(p_end2);

        //Transitions
        // T1 ------------------------------------------------
        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "T1";
        t1.InputPlaceName.add("P_R");
        t1.InputPlaceName.add("P_st");

        Condition T1Ct1 = new Condition(t1, "P_R", TransitionCondition.NotNull);
        Condition T1Ct2 = new Condition(t1, "P_st", TransitionCondition.NotNull);
        T1Ct1.SetNextCondition(LogicConnector.AND, T1Ct2);

        GuardMapping grdT1 = new GuardMapping();
        grdT1.condition = T1Ct1;

        ArrayList<PlaceNameWithWeight> inputT1 = new ArrayList<>();
        inputT1.add(new PlaceNameWithWeight("P_R", 1F));
        inputT1.add(new PlaceNameWithWeight("P_st", 1F));

        ArrayList<String> OutputT1 = new ArrayList<>();
        OutputT1.add("P_l");

        grdT1.Activations.add(new Activation(t1, flrs_plus, inputT1, TransitionOperation.FLRS, OutputT1));
        t1.GuardMappingList.add(grdT1);

        t1.Delay = 0;
        pn.Transitions.add(t1);

        // T2 ------------------------------------------------
        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "T2";
        t2.InputPlaceName.add("P_l");

        Condition T2Ct1 = new Condition(t2, "P_l", TransitionCondition.NotNull);

        GuardMapping grdT2 = new GuardMapping();
        grdT2.condition = T2Ct1;

        ArrayList<PlaceNameWithWeight> inputT2 = new ArrayList<>();
        inputT2.add(new PlaceNameWithWeight("P_l", 1F));

        ArrayList<String> OutputT2 = new ArrayList<>();
        OutputT2.add("P_l2");

        grdT2.Activations.add(new Activation(t2, flrs_move, inputT2, TransitionOperation.FLRS, OutputT2));
        grdT2.Activations.add(new Activation(t2, "P_l", TransitionOperation.SendOverNetwork, "F2"));

        t2.GuardMappingList.add(grdT2);

        t2.Delay = 0;
        pn.Transitions.add(t2);

        // T_out ------------------------------------------------
        PetriTransition t_out = new PetriTransition(pn);
        t_out.TransitionName = "T_out";
        t_out.InputPlaceName.add("P_l2");
        t_out.InputPlaceName.add("P_TL");

        Condition TOutCt1 = new Condition(t_out, "P_l2", TransitionCondition.NotNull);
        Condition TOutCt2 = new Condition(t_out, "P_TL", TransitionCondition.Equal, "Green");
        TOutCt1.SetNextCondition(LogicConnector.AND, TOutCt2);

        GuardMapping grdTOut = new GuardMapping();
        grdTOut.condition = TOutCt1;

        grdTOut.Activations.add(new Activation(t_out, "P_l2", TransitionOperation.SendOverNetwork, "Pout"));

        ArrayList<PlaceNameWithWeight> inputTL = new ArrayList<>();
        inputTL.add(new PlaceNameWithWeight("P_TL", 1F));
        ArrayList<String> outputTL = new ArrayList<>();
        outputTL.add("P_TL");
        grdTOut.Activations.add(new Activation(t_out, flrs_move, inputTL, TransitionOperation.FLRS, outputTL));

        t_out.GuardMappingList.add(grdTOut);
        t_out.Delay = 0;
        pn.Transitions.add(t_out);

        //exit lane transitions
        PetriTransition t_e2 = new PetriTransition(pn);
        t_e2.TransitionName = "t_e2";
        t_e2.InputPlaceName.add("P_e_i2");

        Condition Te2Ct1 = new Condition(t_e2, "P_e_i2", TransitionCondition.NotNull);
        GuardMapping grdTe2 = new GuardMapping();
        grdTe2.condition = Te2Ct1;

        grdTe2.Activations.add(new Activation(t_e2, "P_e_i2", TransitionOperation.SendOverNetwork, "P_End2"));
        t_e2.GuardMappingList.add(grdTe2);
        t_e2.Delay = 0;
        pn.Transitions.add(t_e2);
        // end of transition declaration

        System.out.println("Lane2 started \n ------------------------------");
        pn.Delay = 3000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
