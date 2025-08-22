package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class FXMLLoginDesign implements Initializable{
	
	@FXML
    private Button fp_BackBtn;

    @FXML
    private Button fp_ConfirmBtn;

    @FXML
    private AnchorPane fp_FogotForm;

    @FXML
    private PasswordField fp_Password;

    @FXML
    private TextField fp_PhoneNumber;

    @FXML
    private PasswordField fp_RePass;
    
    @FXML
    private AnchorPane loginForm;

    @FXML
    private Button ls_AlreadyHave;

    @FXML
    private Button ls_CreateBtn;

    @FXML
    private Label ls_CreateLabel;

    @FXML
    private AnchorPane ls_Form;

    @FXML
    private Label ls_LoginLabel;

    @FXML
    private Hyperlink rs_ForgotPass;

    @FXML
    private Button rs_LoginBtn;

    @FXML
    private AnchorPane rs_LoginForm;

    @FXML
    private PasswordField rs_Password;

    @FXML
    private TextField rs_PhoneNumber;

    @FXML
    private PasswordField su_Password;

    @FXML
    private TextField su_PhoneNumber;

    @FXML
    private PasswordField su_RePass;

    @FXML
    private Button su_SignupBtn;

    @FXML
    private AnchorPane su_SignupForm;

    @FXML
    private TextField su_Username;
    
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;
    private Alert alert;
    
    public void loginBtn() {
    	if(rs_PhoneNumber.getText().isEmpty() || rs_Password.getText().isEmpty()) {
    		alert = new Alert(AlertType.ERROR);
    		alert.setTitle("Thông báo lỗi");
    		alert.setHeaderText(null);
    		alert.setContentText("Nhập vào ô trống!");
    		alert.showAndWait();
    	}
    	else {
    		String selectData = "SELECT phonenumber, password FROM user_data WHERE phonenumber = ? and password = ?";
    		connect = database.connectDB();
    		
    		try {
    			prepare = connect.prepareStatement(selectData);
    			prepare.setString(1, rs_PhoneNumber.getText());
    			prepare.setString(2, rs_Password.getText());
    			
    			result = prepare.executeQuery();
    			
    			if(result.next()) {
    				data.phonenumber = rs_PhoneNumber.getText();
    				
    				//Chuyen canh den mainform
    				Parent root = FXMLLoader.load(getClass().getResource("mainDesign.fxml"));
    				Stage stage = new Stage();
    				Scene scene = new Scene(root);
    				stage.setTitle("Chat Application");
    				stage.setMinWidth(1300);
    				stage.setMinHeight(750);
    				stage.setScene(scene);
    				stage.show();
    				rs_LoginBtn.getScene().getWindow().hide();    				
    			}
    			else {
    				alert = new Alert(AlertType.ERROR);
    				alert.setTitle("Thông báo lỗi");
    				alert.setHeaderText(null);
    				alert.setContentText("Số điện thoại hoặc mật khẩu không đúng!");
    				alert.showAndWait();
    			}
    		}
    		catch(Exception e) {e.printStackTrace();}
    	}
    }
    
    public void switchFogotPass() {
    	rs_LoginForm.setVisible(false);
    	fp_FogotForm.setVisible(true);
    }
    
    public void backToLoginForm() {
    	rs_LoginForm.setVisible(true);
    	fp_FogotForm.setVisible(false);
    }
    
    public void fogotBtn() {
    	if(fp_PhoneNumber.getText().isEmpty() || fp_Password.getText().isEmpty() || fp_RePass.getText().isEmpty()) {
    		alert = new Alert(AlertType.ERROR);
    		alert.setTitle("Thông báo lỗi");
    		alert.setHeaderText(null);
    		alert.setContentText("Nhập vào ô trống!");
    		alert.showAndWait();
    	}
    	else {
    		String selectData = "SELECT phonenumber FROM user_data WHERE phonenumber = ?";
    		connect = database.connectDB();
    		
    		try {
    			prepare = connect.prepareStatement(selectData);
    			prepare.setString(1, fp_PhoneNumber.getText());
    			result = prepare.executeQuery();

    			if(result.next()) {
    				if(fp_Password.getText().length() < 8) {
        				alert = new Alert(AlertType.ERROR);
        	    		alert.setTitle("Thông báo lỗi");
        	    		alert.setHeaderText(null);
        	    		alert.setContentText("Mật khẩu ít nhất 8 ký tự!");
        	    		alert.showAndWait();
    				}
    				
    				else if(!fp_Password.getText().equals(fp_RePass.getText())) {    					
    					alert = new Alert(AlertType.ERROR);
        	    		alert.setTitle("Thông báo lỗi");
        	    		alert.setHeaderText(null);
        	    		alert.setContentText("Mật khẩu nhập lại không trùng khớp!");
        	    		alert.showAndWait();
    				}
    				else {
        	    		String updatePass = "UPDATE user_data SET password = '" + fp_Password.getText() + "' WHERE phonenumber = '" + fp_PhoneNumber.getText() + "'";
    					prepare = connect.prepareStatement(updatePass);
    					prepare.executeUpdate();
    					
    					alert = new Alert(AlertType.INFORMATION);
        	    		alert.setTitle("Thông báo");
        	    		alert.setHeaderText(null);
        	    		alert.setContentText("Thay đổi mật khẩu thành công!");
        	    		alert.showAndWait();
        	    		
        	    		fp_PhoneNumber.setText("");
        	    		fp_Password.setText("");
        	    		fp_RePass.setText("");
        	    		
        	    		fp_FogotForm.setVisible(false);
            			rs_LoginForm.setVisible(true);
    				}
    			}
    			else {
    				alert = new Alert(AlertType.ERROR);
    	    		alert.setTitle("Thông báo lỗi");
    	    		alert.setHeaderText(null);
    	    		alert.setContentText("Số điện thoại không đúng!");
    	    		alert.showAndWait();
    			}
    		}
    		catch(Exception e) {e.printStackTrace();}
    	}
    }
    
    public void signupBtn() {
    	if(su_Username.getText().isEmpty() || su_PhoneNumber.getText().isEmpty() || su_Password.getText().isEmpty() || su_RePass.getText().isEmpty()) {
    		alert = new Alert(AlertType.ERROR);
    		alert.setTitle("Thông báo lỗi");
    		alert.setHeaderText(null);
    		alert.setContentText("Nhập vào ô trống!");
    		alert.showAndWait();
    	}
    	else if(su_PhoneNumber.getText().length() < 10) {
			alert = new Alert(AlertType.ERROR);
    		alert.setTitle("Thông báo lỗi");
    		alert.setHeaderText(null);
    		alert.setContentText("Số điện thoại ít nhất 10 số!");
    		alert.showAndWait();
		}
    	else {
    		String suData = "INSERT INTO user_data (username, password, phonenumber)" + "VALUES(?,?,?)";
    		connect = database.connectDB();
    		
    		try {
    			String checkPhoneNumber = "SELECT phonenumber FROM user_data WHERE phonenumber = '" + su_PhoneNumber.getText() + "'";
    			prepare = connect.prepareStatement(checkPhoneNumber);
    			result = prepare.executeQuery();
    			
    			if(result.next()) {
    				alert = new Alert(AlertType.ERROR);
    	    		alert.setTitle("Thông báo lỗi");
    	    		alert.setHeaderText(null);
    	    		alert.setContentText(su_PhoneNumber.getText() + " đã được sử dụng, vui lòng nhập số điện thoại khác!");
    	    		alert.showAndWait();
    			}
    			else if(su_Password.getText().length() < 8) {
    				alert = new Alert(AlertType.ERROR);
    	    		alert.setTitle("Thông báo lỗi");
    	    		alert.setHeaderText(null);
    	    		alert.setContentText("Mật khẩu ít nhất 8 ký tự!");
    	    		alert.showAndWait();
    			}
    			else if(!su_Password.getText().equals(su_RePass.getText())) {
    				alert = new Alert(AlertType.ERROR);
    	    		alert.setTitle("Thông báo lỗi");
    	    		alert.setHeaderText(null);
    	    		alert.setContentText("Mật khẩu nhập lại không trùng khớp!");
    	    		alert.showAndWait();
    			}
    			else {    				
    				prepare = connect.prepareStatement(suData);
    				prepare.setString(1, su_Username.getText());
    				prepare.setString(2, su_Password.getText());
    				prepare.setString(3, su_PhoneNumber.getText());
    				prepare.executeUpdate();
    				
    				alert = new Alert(AlertType.INFORMATION);
    				alert.setTitle("Thông báo");
    				alert.setHeaderText(null);
    				alert.setContentText("Đăng ký tài khoản thành công!");
    				alert.showAndWait();
    				
    				su_Username.setText("");
    				su_Password.setText("");
    				su_PhoneNumber.setText("");
    				su_RePass.setText("");
    				
    				TranslateTransition slider = new TranslateTransition();
    				slider.setNode(ls_Form);
    				slider.setToX(0);
    				slider.setDuration(Duration.seconds(0.5));
    				slider.setOnFinished((ActionEvent e) -> {
    					ls_AlreadyHave.setVisible(false);
    					ls_CreateBtn.setVisible(true);
    					ls_LoginLabel.setVisible(false);
    					ls_CreateLabel.setVisible(true);
    				});
    				slider.play();
    			}
    		}
    		catch(Exception e) {e.printStackTrace();}
    	}
    }
    
    public void switchFrom(ActionEvent event) {
    	TranslateTransition slider = new TranslateTransition();
    	
    	if(event.getSource() == ls_CreateBtn) {
    		slider.setNode(ls_Form);
    		slider.setToX(300);
    		slider.setDuration(Duration.seconds(0.5));
    		slider.setOnFinished((ActionEvent e) -> {
    			ls_AlreadyHave.setVisible(true);
    			ls_CreateBtn.setVisible(false);
    			ls_LoginLabel.setVisible(true);
    			ls_CreateLabel.setVisible(false);
    			fp_FogotForm.setVisible(false);
    			rs_LoginForm.setVisible(true);
    		});
    		slider.play();
    	}
    	else if(event.getSource() == ls_AlreadyHave) {
    		slider.setNode(ls_Form);
    		slider.setToX(0);
    		slider.setDuration(Duration.seconds(0.5));
    		slider.setOnFinished((ActionEvent e) -> {
    			ls_AlreadyHave.setVisible(false);
    			ls_CreateBtn.setVisible(true);
    			ls_LoginLabel.setVisible(false);
    			ls_CreateLabel.setVisible(true);
    			fp_FogotForm.setVisible(false);
    			rs_LoginForm.setVisible(true);
    		});
    		slider.play();
    	}
    }

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
	}
}