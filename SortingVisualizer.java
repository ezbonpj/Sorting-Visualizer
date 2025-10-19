import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SortingVisualizer extends JPanel implements ActionListener {

    private int[] array;
    private int delay = 50;
    private Timer timer;
    private boolean sorting = false;
    private String algorithm = "Bubble Sort";

    // GUI Components
    private JComboBox<String> algoBox;
    private JButton startButton, resetButton;

    public SortingVisualizer() {
        array = new int[100];
        generateArray();

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(Color.DARK_GRAY);

        algoBox = new JComboBox<>(new String[]{
                "Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort"
        });

        startButton = new JButton("Start");
        resetButton = new JButton("Reset");

        startButton.addActionListener(this);
        resetButton.addActionListener(this);

        controlPanel.add(new JLabel("Algorithm: "));
        controlPanel.add(algoBox);
        controlPanel.add(startButton);
        controlPanel.add(resetButton);

        add(controlPanel, BorderLayout.SOUTH);
    }

    private void generateArray() {
        Random rand = new Random();
        array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(400) + 20;
        }
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth() / array.length;

        for (int i = 0; i < array.length; i++) {
            int height = array[i];
            g.setColor(Color.CYAN);
            g.fillRect(i * width, getHeight() - height, width - 2, height);
        }
    }

    private void bubbleSort() throws InterruptedException {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    repaint();
                    Thread.sleep(delay);
                }
            }
        }
    }

    private void selectionSort() throws InterruptedException {
        for (int i = 0; i < array.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[min]) {
                    min = j;
                }
            }
            int temp = array[min];
            array[min] = array[i];
            array[i] = temp;
            repaint();
            Thread.sleep(delay);
        }
    }

    private void insertionSort() throws InterruptedException {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
                repaint();
                Thread.sleep(delay);
            }
            array[j + 1] = key;
            repaint();
            Thread.sleep(delay);
        }
    }

    private void mergeSort(int low, int high) throws InterruptedException {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(low, mid);
            mergeSort(mid + 1, high);
            merge(low, mid, high);
        }
    }

    private void merge(int low, int mid, int high) throws InterruptedException {
        int n1 = mid - low + 1;
        int n2 = high - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = array[low + i];
        for (int j = 0; j < n2; j++)
            R[j] = array[mid + 1 + j];

        int i = 0, j = 0, k = low;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
            repaint();
            Thread.sleep(delay);
        }

        while (i < n1) {
            array[k++] = L[i++];
            repaint();
            Thread.sleep(delay);
        }
        while (j < n2) {
            array[k++] = R[j++];
            repaint();
            Thread.sleep(delay);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == resetButton) {
            sorting = false;
            generateArray();
        } else if (e.getSource() == startButton && !sorting) {
            sorting = true;
            algorithm = (String) algoBox.getSelectedItem();
            new Thread(() -> {
                try {
                    switch (algorithm) {
                        case "Bubble Sort":
                            bubbleSort();
                            break;
                        case "Selection Sort":
                            selectionSort();
                            break;
                        case "Insertion Sort":
                            insertionSort();
                            break;
                        case "Merge Sort":
                            mergeSort(0, array.length - 1);
                            break;
                    }
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                sorting = false;
            }).start();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sorting Visualizer");
        SortingVisualizer panel = new SortingVisualizer();
        frame.add(panel);
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
