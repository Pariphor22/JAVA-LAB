interface Printer {
    void print();
}

interface Scanner {
    void scan();
}

class MultiFunctionMachine implements Printer, Scanner {
    private String machineName;
    private int machineId;

    public String getMachineName() { return machineName; }
    public void setMachineName(String machineName) { this.machineName = machineName; }
    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }

    @Override
    public void print() { System.out.println("Printing document."); }

    @Override
    public void scan() { System.out.println("Scanning document."); }
}

public class Question17 {
    public static void main(String[] args) {
        MultiFunctionMachine machine = new MultiFunctionMachine();
        machine.setMachineName("Office Pro");
        machine.setMachineId(17);
        System.out.println("Machine: " + machine.getMachineName());
        System.out.println("ID: " + machine.getMachineId());
        machine.print();
        machine.scan();
    }
}
