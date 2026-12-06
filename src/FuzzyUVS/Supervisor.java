package FuzzyUVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataInteger;
import DataObjects.DataTransfer;
import DataOnly.Fuzzy;
import DataOnly.PlaceNameWithWeight;
import DataOnly.TransferOperation;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.util.ArrayList;

public class Supervisor {
    public static void main(String[] args) {
        //Main petri net declaration for Supervisor
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Supervisor";
        pn.NetworkPort = 1088;

        //input places
        DataFuzzy f1 = new DataFuzzy();
        f1.SetName("F1");
        pn.PlaceList.add(f1);

        DataFuzzy f2 = new DataFuzzy();
        f2.SetName("F2");
        pn.PlaceList.add(f2);

        DataFuzzy f3 = new DataFuzzy();
        f3.SetName("F3");
        pn.PlaceList.add(f3);

        DataFuzzy f4 = new DataFuzzy();
        f4.SetName("F4");
        pn.PlaceList.add(f4);

        //Integer Places
        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        pn.PlaceList.add(d4);

        //Transfer Places
        DataTransfer op1 = new DataTransfer();
        op1.SetName("op1");
        op1.Value = new TransferOperation("localhost", "1087", "d1");
        pn.PlaceList.add(op1);

        DataTransfer op2 = new DataTransfer();
        op2.SetName("op2");
        op2.Value = new TransferOperation("localhost", "1087", "d2");
        pn.PlaceList.add(op2);

        DataTransfer op3 = new DataTransfer();
        op3.SetName("op3");
        op3.Value = new TransferOperation("localhost", "1087", "d3");
        pn.PlaceList.add(op3);

        DataTransfer op4 = new DataTransfer();
        op4.SetName("op4");
        op4.Value = new TransferOperation("localhost", "1087", "d4");
        pn.PlaceList.add(op4);

        //Constant Places
        DataInteger eight = new DataInteger();
        eight.SetName("8");
        eight.SetValue(8);
        pn.ConstantPlaceList.add(eight);

        DataInteger six = new DataInteger();
        six.SetName("6");
        six.SetValue(6);
        pn.ConstantPlaceList.add(six);

        DataInteger four= new DataInteger();
        four.SetName("4");
        four.SetValue(4);
        pn.ConstantPlaceList.add(four);

        DataInteger five = new DataInteger();
        five.SetName("5");
        five.SetValue(5);
        pn.ConstantPlaceList.add(five);

        DataInteger two = new DataInteger();
        two.SetName("2");
        two.SetValue(2);
        pn.ConstantPlaceList.add(two);

        DataFuzzy pl = new DataFuzzy();
        pl.SetName("PL");
        pl.SetValue(new Fuzzy(1.0F));
        pn.ConstantPlaceList.add(pl);

        //Transitions
        PetriTransition to = new PetriTransition(pn);
        to.TransitionName = "To";
        to.InputPlaceName.add("F1");
        to.InputPlaceName.add("F2");
        to.InputPlaceName.add("F3");
        to.InputPlaceName.add("F4");

        // 0 Lanes Jam (No Traffic Jam)
        addSupervisorGuard(to, false, false, false, false, "5", "5", "5", "5");

        // 1 Lane Jam
        addSupervisorGuard(to, true, false, false, false, "8", "4", "4", "4");
        addSupervisorGuard(to, false, true, false, false, "4", "8", "4", "4");
        addSupervisorGuard(to, false, false, true, false, "4", "4", "8", "4");
        addSupervisorGuard(to, false, false, false, true, "4", "4", "4", "8");

        // 2 Lanes Jam
        addSupervisorGuard(to, true, true, false, false, "6", "6", "4", "4");
        addSupervisorGuard(to, false, true, true, false, "4", "6", "6", "4");
        addSupervisorGuard(to, false, false, true, true, "4", "4", "6", "6");
        addSupervisorGuard(to, true, false, false, true, "6", "4", "4", "6");
        addSupervisorGuard(to, true, false, true, false, "6", "4", "6", "4");
        addSupervisorGuard(to, false, true, false, true, "4", "6", "4", "6");

        // 3 Lanes Jam
        addSupervisorGuard(to, true, true, true, false, "6", "6", "6", "2");
        addSupervisorGuard(to, true, true, false, true, "6", "6", "2", "6");
        addSupervisorGuard(to, true, false, true, true, "6", "2", "6", "6");
        addSupervisorGuard(to, false, true, true, true, "2", "6", "6", "6");

        // 4 Lanes Jam (All lanes traffic jam)
        addSupervisorGuard(to, true, true, true, true, "5", "5", "5", "5");

        pn.Transitions.add(to);

        //T1
        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "T1";
        t1.InputPlaceName.add("d1");

        Condition T1Ct1 = new Condition(t1, "d1", TransitionCondition.NotNull);

        GuardMapping grdT1 = new GuardMapping();
        grdT1.condition = T1Ct1;

        grdT1.Activations.add(new Activation(t1, "d1", TransitionOperation.SendOverNetwork, "op1"));

        t1.GuardMappingList.add(grdT1);
        t1.Delay = 5;
        pn.Transitions.add(t1);

        //T2
        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "T2";
        t2.InputPlaceName.add("d2");

        Condition T2Ct1 = new Condition(t2, "d2", TransitionCondition.NotNull);

        GuardMapping grdT2 = new GuardMapping();
        grdT2.condition = T2Ct1;

        grdT2.Activations.add(new Activation(t2, "d2", TransitionOperation.SendOverNetwork, "op2"));

        t2.GuardMappingList.add(grdT2);
        t2.Delay = 5;
        pn.Transitions.add(t2);

        //T3
        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "T3";
        t3.InputPlaceName.add("d3");

        Condition T3Ct1 = new Condition(t3, "d3", TransitionCondition.NotNull);

        GuardMapping grdT3 = new GuardMapping();
        grdT3.condition = T3Ct1;

        grdT3.Activations.add(new Activation(t3, "d3", TransitionOperation.SendOverNetwork, "op3"));

        t3.GuardMappingList.add(grdT3);
        t3.Delay = 5;
        pn.Transitions.add(t3);

        //T4
        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "T4";
        t4.InputPlaceName.add("d4");

        Condition T4Ct1 = new Condition(t4, "d4", TransitionCondition.NotNull);

        GuardMapping grdT4 = new GuardMapping();
        grdT4.condition = T4Ct1;

        grdT4.Activations.add(new Activation(t4, "d4", TransitionOperation.SendOverNetwork, "op4"));

        t4.GuardMappingList.add(grdT4);
        t4.Delay = 5;
        pn.Transitions.add(t4);

        System.out.println("Supervisor started \n ------------------------------");
        pn.Delay = 3000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }

    private static void addSupervisorGuard(PetriTransition transition,
                                           boolean f1Jam, boolean f2Jam, boolean f3Jam, boolean f4Jam,
                                           String d1Val, String d2Val, String d3Val, String d4Val) {

        // Create conditions (True = PL / Jam, False = NotEqual PL / No Jam)
        Condition c1 = new Condition(transition, "F1", f1Jam ? TransitionCondition.Equal : TransitionCondition.NotEqual, "PL");
        Condition c2 = new Condition(transition, "F2", f2Jam ? TransitionCondition.Equal : TransitionCondition.NotEqual, "PL");
        Condition c3 = new Condition(transition, "F3", f3Jam ? TransitionCondition.Equal : TransitionCondition.NotEqual, "PL");
        Condition c4 = new Condition(transition, "F4", f4Jam ? TransitionCondition.Equal : TransitionCondition.NotEqual, "PL");

        c4.SetNextCondition(LogicConnector.AND, c3);
        c3.SetNextCondition(LogicConnector.AND, c2);
        c2.SetNextCondition(LogicConnector.AND, c1);

        GuardMapping grd = new GuardMapping();
        grd.condition = c4;

        grd.Activations.add(new Activation(transition, d1Val, TransitionOperation.Move, "d1"));
        grd.Activations.add(new Activation(transition, d2Val, TransitionOperation.Move, "d2"));
        grd.Activations.add(new Activation(transition, d3Val, TransitionOperation.Move, "d3"));
        grd.Activations.add(new Activation(transition, d4Val, TransitionOperation.Move, "d4"));

        transition.GuardMappingList.add(grd);
    }
}
