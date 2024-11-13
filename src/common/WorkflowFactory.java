package common;

public class WorkflowFactory {
    public static Workflow assignmentWorkflow() {
        final Workflow workflow = new Workflow(31);

        workflow.addEdge(1, 31);
        workflow.addEdge(2, 1);
        workflow.addEdge(3, 8);
        workflow.addEdge(4, 3);
        workflow.addEdge(5, 2);
        workflow.addEdge(6, 16);
        workflow.addEdge(7, 6);
        workflow.addEdge(8, 7);
        workflow.addEdge(9, 8);
        workflow.addEdge(10, 9);
        workflow.addEdge(11, 1);
        workflow.addEdge(12, 5);
        workflow.addEdge(13, 12);
        workflow.addEdge(14, 13);
        workflow.addEdge(15, 11);
        workflow.addEdge(16, 5);
        workflow.addEdge(17, 16);
        workflow.addEdge(17, 15);
        workflow.addEdge(18, 17);

        workflow.addEdge(19, 18);
        workflow.addEdge(20, 19);
        workflow.addEdge(21, 18);
        workflow.addEdge(22, 21);
        workflow.addEdge(23, 22);
        workflow.addEdge(24, 5);
        workflow.addEdge(25, 24);
        workflow.addEdge(26, 25);
        workflow.addEdge(27, 26);
        workflow.addEdge(28, 26);
        workflow.addEdge(29, 27);
        workflow.addEdge(29, 28);
        workflow.addEdge(30, 4);
        workflow.addEdge(30, 10);
        workflow.addEdge(30, 14);
        workflow.addEdge(30, 20);
        workflow.addEdge(30, 23);
        workflow.addEdge(30, 29);

        workflow.addOrReplaceJobType("onnx", 3);
        workflow.addOrReplaceJobType("muse", 10);
        workflow.addOrReplaceJobType("emboss", 2);
        workflow.addOrReplaceJobType("blur", 5);
        workflow.addOrReplaceJobType("wave", 6);
        workflow.addOrReplaceJobType("vii", 14);
        workflow.addOrReplaceJobType("night", 18);

        workflow.setJobType(1, "onnx");
        workflow.setDueDate(1, 172);
        workflow.setJobType(2, "muse");
        workflow.setDueDate(2, 82);
        workflow.setJobType(3, "emboss");
        workflow.setDueDate(3, 18);
        workflow.setJobType(4, "emboss");
        workflow.setDueDate(4, 61);
        workflow.setJobType(5, "blur");
        workflow.setDueDate(5, 93);
        workflow.setJobType(6, "emboss");
        workflow.setDueDate(6, 71);
        workflow.setJobType(7, "vii");
        workflow.setDueDate(7, 217);
        workflow.setJobType(8, "blur");
        workflow.setDueDate(8, 295);
        workflow.setJobType(9, "wave");
        workflow.setDueDate(9, 290);
        workflow.setJobType(10, "blur");
        workflow.setDueDate(10, 287);
        workflow.setJobType(11, "blur");
        workflow.setDueDate(11, 253);
        workflow.setJobType(12, "emboss");
        workflow.setDueDate(12, 307);
        workflow.setJobType(13, "onnx");
        workflow.setDueDate(13, 279);
        workflow.setJobType(14, "onnx");
        workflow.setDueDate(14, 73);
        workflow.setJobType(15, "blur");
        workflow.setDueDate(15, 355);
        workflow.setJobType(16, "wave");
        workflow.setDueDate(16, 34);
        workflow.setJobType(17, "wave");
        workflow.setDueDate(17, 233);
        workflow.setJobType(18, "wave");
        workflow.setDueDate(18, 77);
        workflow.setJobType(19, "emboss");
        workflow.setDueDate(19, 88);
        workflow.setJobType(20, "onnx");
        workflow.setDueDate(20, 122);
        workflow.setJobType(21, "emboss");
        workflow.setDueDate(21, 71);
        workflow.setJobType(22, "onnx");
        workflow.setDueDate(22, 181);
        workflow.setJobType(23, "vii");
        workflow.setDueDate(23, 340);
        workflow.setJobType(24, "blur");
        workflow.setDueDate(24, 141);
        workflow.setJobType(25, "night");
        workflow.setDueDate(25, 209);
        workflow.setJobType(26, "muse");
        workflow.setDueDate(26, 217);
        workflow.setJobType(27, "emboss");
        workflow.setDueDate(27, 256);
        workflow.setJobType(28, "onnx");
        workflow.setDueDate(28, 144);
        workflow.setJobType(29, "wave");
        workflow.setDueDate(29, 307);
        workflow.setJobType(30, "emboss");
        workflow.setDueDate(30, 329);
        workflow.setJobType(31, "muse");
        workflow.setDueDate(31, 269);

        return workflow;
    }


}
