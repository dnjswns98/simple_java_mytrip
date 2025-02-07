package com.ssafy.trip.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.ssafy.trip.model.dto.FestivalDto;
import com.ssafy.trip.model.dto.FestivalSearchDto;
import com.ssafy.trip.model.dto.TripDto;
import com.ssafy.trip.model.dto.TripSearchDto;
import com.ssafy.trip.model.service.FestivalService;
import com.ssafy.trip.model.service.FestivalServiceImpl;
import com.ssafy.trip.model.service.TripService;
import com.ssafy.trip.model.service.TripServiceImpl;

public class TripInfoView {

	/** model들 */
	private TripService tripService;
	private FestivalService festivalService;

	/** main 화면 */
	private JFrame frame;

	/** 관광지 이미지 표시 Panel */
	private JLabel imgL;
	private JLabel[] tripInfoL;
	private JLabel[] festivalInfoL;

	/** 조회 조건 */
	private JComboBox<String> findC;
	private JTextField wordTf;
	private JButton searchBt;
	
	CardLayout cardLayout;
	JPanel cardPanel;
	
	
	/** 조회 내용 표시할 table */
	private DefaultTableModel tripModel;
	private JTable tripTable;
	private JScrollPane tripPan;
	private String[] title = { "번호", "관광지명", "도로명주소", "지번주소", "전화번호" };
	
	
	/** 축제 조회 내용 */
	private DefaultTableModel festivalModel;
	private JTable festivalTable;
	private JScrollPane festivalPan;
	private String[] festivalTitle = {"번호", "축제명", "도로명주소","지번주소","전화번호"};
	
	/** 검색 조건 */
	private String key;
	private String[] choice = { "검색조건선택", "관광지명", "주소" };
	/** 검색할 단어 */
	private String word;

	/** 화면에 표시하고 있는 주택 */
	private TripDto curTrip;
	private FestivalDto curFestival;
	public TripInfoView() {
		/* Service들 생성 */
		tripService = new TripServiceImpl();
		festivalService = new FestivalServiceImpl();

		/* 메인 화면 설정 */
		frame = new JFrame("Enjoy! Trip - 즐거운 여행");
//		frame.addWindowListener(new WindowAdapter() {
//			public void windowClosing(WindowEvent e){
//				frame.dispose();
//			}
//		});

		setMain();

		frame.setSize(1200, 800);
		frame.setResizable(true);
		frame.setVisible(true);
		showTripInfo(0);
	}
	private void showTripInfo(int num) {
		cardLayout.show(cardPanel, "TripInfo");
		curTrip = tripService.search(num);
		
		tripInfoL[0].setText("");
		tripInfoL[1].setText("");
		tripInfoL[2].setText(curTrip.getTouristDestination());
		tripInfoL[3].setText(curTrip.getStreetAddress());
		tripInfoL[4].setText(curTrip.getLotAddress());
		tripInfoL[5].setText(curTrip.getLat() + "");
		tripInfoL[6].setText(curTrip.getLng() + "");
		tripInfoL[7].setText(curTrip.getTel());
		tripInfoL[8].setText(curTrip.getInfo());
		tripInfoL[9].setText("");
		
		ImageIcon icon = null;
		if (curTrip.getImg() != null && curTrip.getImg().trim().length() != 0) {
			String img = curTrip.getImg();
			File file = new File("img", img);

			if (!file.exists())
				img = "no_image.jpg";
			icon = new ImageIcon("img/" + img);

		} else {
			icon = new ImageIcon("img/no_image.jpg");
		}
		Image image = icon.getImage();
		Image changeImage = image.getScaledInstance(570, 470, Image.SCALE_SMOOTH);
		ImageIcon changeIcon = new ImageIcon(changeImage);
		imgL.setIcon(changeIcon);
	}
	private void showFestivalInfo(int num) {
		cardLayout.show(cardPanel, "FestivalInfo");
		curFestival = festivalService.Search(num);
		
		festivalInfoL[0].setText(curFestival.getName());
		festivalInfoL[1].setText(curFestival.getContent());
		festivalInfoL[2].setText(curFestival.getDestination());
		festivalInfoL[3].setText(curFestival.getStreetAddress());
		festivalInfoL[4].setText(curFestival.getLotAddress());
		festivalInfoL[5].setText(curFestival.getLot() + "");
		festivalInfoL[6].setText(curFestival.getLng() + "");
		festivalInfoL[7].setText(curFestival.getTel());
		festivalInfoL[8].setText(curFestival.getInfo());
		festivalInfoL[9].setText("");
		
		ImageIcon icon = new ImageIcon("img/no_image.jpg");
		Image image = icon.getImage();
		Image changeImage = image.getScaledInstance(570, 470, Image.SCALE_SMOOTH);
		ImageIcon changeIcon = new ImageIcon(changeImage);
		imgL.setIcon(changeIcon);
	}
	/** 메인 화면인 관광지 목록을 위한 화면 셋팅하는 메서드 */
	public void setMain() {

		/* 왼쪽 화면을 위한 설정 */
		JPanel left = new JPanel(new BorderLayout());
		JPanel leftCenter = new JPanel(new BorderLayout(0, 10));
		JPanel leftR = new JPanel(new GridLayout(10, 2));
		leftR.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
		
		cardLayout = new CardLayout();
		cardPanel = new JPanel(cardLayout);
		
		String[] info = { "", "", "관광지명", "도로명주소", "지번주소", "위도", "경도", "전화번호", "관광지정보", "" };
		int size = info.length;
		JLabel infoL[] = new JLabel[size];
		tripInfoL = new JLabel[size];
		JPanel tripinfoPanel = new JPanel(new GridLayout(size, 2));
		for (int i = 0; i < size; i++) {
			infoL[i] = new JLabel(info[i]);
			tripInfoL[i] = new JLabel("");
			tripinfoPanel.add(infoL[i]);
			tripinfoPanel.add(tripInfoL[i]);
		}
		String[] festivalInfo = {"축제명","축제내용","개최장소","도로명주소","지번주소","위도","경도","전화번호","관련정보",""};
		size = festivalInfo.length;
		JLabel finfoL[] = new JLabel[size];
		festivalInfoL = new JLabel[size];
		JPanel festivalInfoPanel = new JPanel(new GridLayout(size ,2));
		for(int i =0;i<size;i++) {
			finfoL[i] = new JLabel(festivalInfo[i]);
			festivalInfoL[i] = new JLabel("");
			festivalInfoPanel.add(finfoL[i]);
			festivalInfoPanel.add(festivalInfoL[i]);
		}
		
		cardPanel.add(tripinfoPanel, "TripInfo");
		cardPanel.add(festivalInfoPanel, "FestivalInfo");
		
		imgL = new JLabel();
		leftCenter.add(imgL, "Center");
		leftCenter.add(cardPanel, "South");

		left.add(new JLabel("관광지 정보", JLabel.CENTER), "North");
		left.add(leftCenter, "Center");
		
		/* 오른쪽 화면을 위한 설정 */
		JPanel right = new JPanel(new BorderLayout());
		JPanel rightTop = new JPanel(new GridLayout(4, 2));

		JPanel rightTop2 = new JPanel(new GridLayout(1, 3));
		String[] item = { "검색조건선택", "관광지명", "주소" };
		findC = new JComboBox<String>(item);
		wordTf = new JTextField();
		searchBt = new JButton("검색");

		rightTop2.add(findC);
		rightTop2.add(wordTf);
		rightTop2.add(searchBt);

		rightTop.add(new Label(""));
		rightTop.add(new Label(""));
		rightTop.add(rightTop2);
		rightTop.add(new Label(""));
		
		JPanel rightCenter = new JPanel(new GridLayout(4,1,0,5));

		JPanel tripPanel = new JPanel(new BorderLayout());
		tripModel = new DefaultTableModel(title, 20);
		tripTable = new JTable(tripModel);
		tripPan = new JScrollPane(tripTable);
		tripTable.setColumnSelectionAllowed(true);
		
		JPanel festivalPanel = new JPanel(new BorderLayout());
		festivalModel = new DefaultTableModel(festivalTitle, 20);  // Festival 테이블 모델
		festivalTable = new JTable(festivalModel);
		festivalPan = new JScrollPane(festivalTable);
		festivalTable.setColumnSelectionAllowed(true);
		
		tripPanel.add(new JLabel("관광지 정보", JLabel.CENTER), "North");
		rightCenter.add(tripPanel);
		rightCenter.add(tripPan);
		
		
		festivalPanel.add(new JLabel("축제 정보", JLabel.CENTER), "South");
		rightCenter.add(festivalPanel);
		rightCenter.add(festivalPan);
		
		
		right.add(rightTop, "North");
		right.add(rightCenter, "Center");

		JPanel mainP = new JPanel(new GridLayout(1, 2));

		mainP.add(left);
		mainP.add(right);

		mainP.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
		frame.add(mainP, "Center");

		tripTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				int row = tripTable.getSelectedRow();
				int code = Integer.parseInt(((String) tripModel.getValueAt(row, 0)).trim());
				showTripInfo(code);
			}
		});
		festivalTable.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseReleased(MouseEvent e) {
		        int row = festivalTable.getSelectedRow();
		        int code = Integer.parseInt(((String) festivalModel.getValueAt(row, 0)).trim());
		        showFestivalInfo(code);  // 선택한 축제 정보 표시
		    }
		});
		// complete code #01
		searchBt.addActionListener( new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				searchTrips();
				searchFestivals();
			}
		});
		// 참조코드 종료

		showTrips();
		showFestivals();
	}

	/** 검색 조건에 맞는 관광지 검색 */
	private void searchTrips() {
		word = wordTf.getText().trim();
		key = choice[findC.getSelectedIndex()];
		showTrips();
	}
	private void searchFestivals() {
		word = wordTf.getText().trim();
		key = choice[findC.getSelectedIndex()];
		showFestivals();
	}
	/**
	 * 관광지 목록을 갱신하기 위한 메서드
	 */
	public void showTrips() {
		TripSearchDto tripSearchDto = new TripSearchDto();
		if (key != null) {
			if (key.equals("관광지명")) {
				tripSearchDto.setTouristDestination(word);
			} else if (key.equals("주소")) {
				tripSearchDto.setSido(word);
			}
		}

		if (word == null || word.trim().length() == 0)
			findC.setSelectedIndex(0);

		List<TripDto> trips = tripService.searchAll(tripSearchDto);
		if (trips != null) {
			int i = 0;
			String[][] data = new String[trips.size()][5];
			for (TripDto trip : trips) {
				data[i][0] = "" + trip.getNum();
				data[i][1] = trip.getTouristDestination();
				data[i][2] = trip.getStreetAddress();
				data[i][3] = trip.getLotAddress();
				data[i++][4] = trip.getTel();
			}
			tripModel.setDataVector(data, title);
		}
	}
	public void showFestivals() {
		FestivalSearchDto festivalSearchDto = new FestivalSearchDto();
		if(key!=null) {
			if(key.equals("관광지명")) {
				festivalSearchDto.setFestivalDestination(word);
			}else if(key.equals("주소")) {
				festivalSearchDto.setSido(word);
			}
			if (word == null || word.trim().length() == 0)
				findC.setSelectedIndex(0);
			
			List<FestivalDto> festivals = festivalService.searchAll(festivalSearchDto);
			if (festivals != null) {
				int i = 0;
				String[][] data = new String[festivals.size()][5];
				for (FestivalDto festival : festivals) {
					data[i][0] 		= "" + festival.getNum();
					data[i][1] 		= festival.getName();
					data[i][2] 		= festival.getStreetAddress();
					data[i][3] 		= festival.getLotAddress();
					data[i++][4] 	= festival.getTel();
				}
				festivalModel.setDataVector(data, festivalTitle);
			}
		}
	}
//	public static void main(String[] args) {
//		new TripInfoView();
//	}
}
