package application;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

public class FXMLMainDesign implements Initializable {
	
	@FXML
    private AnchorPane account_ChangepassForm;

    @FXML
    private AnchorPane account_DeleteForm;

    @FXML
    private AnchorPane account_Form;

    @FXML
    private AnchorPane account_MenuForm;

    @FXML
    private Button changepass_ConfirmBtn;

    @FXML
    private PasswordField changepass_NewPass;

    @FXML
    private PasswordField changepass_OldPass;

    @FXML
    private TextField changepass_PhoneNumber;

    @FXML
    private PasswordField changepass_ReNewPass;

    @FXML
    private HBox ct_ChatForm;

    @FXML
    private AnchorPane ct_Form;

    @FXML
    private HBox ct_FriendForm;

    @FXML
    private HBox ct_SettingForm;

    @FXML
    private AnchorPane ct_UserForm;

    @FXML
    private AnchorPane data_Form;

    @FXML
    private Button delete_ConfirmBtn;

    @FXML
    private PasswordField delete_Password;

    @FXML
    private TextField delete_PhoneNumber;

    @FXML
    private Button ln_ChatBtn;

    @FXML
    private VBox ln_Form;

    @FXML
    private Button ln_FriendBtn;

    @FXML
    private Button ln_LogoutBtn;

    @FXML
    private Label ln_NameLable;

    @FXML
    private Button ln_SettingBtn;

    @FXML
    private Button ln_UserBtn;

    @FXML
    private AnchorPane main_Form;

    @FXML
    private AnchorPane notification_Form;

    @FXML
    private Button setting_AccountBtn;

    @FXML
    private Button setting_ChangePass;

    @FXML
    private Button setting_DataBtn;

    @FXML
    private Button setting_Delete;

    @FXML
    private Button setting_NotificationBtn;

    @FXML
    private TextField update_Birthday;

    @FXML
    private Button update_CancleBtn;

    @FXML
    private Button update_ClearBtn;

    @FXML
    private Button update_ConfirmBtn;

    @FXML
    private TextField update_Email;

    @FXML
    private ImageView update_Image;

    @FXML
    private Button update_ImportBtn;

    @FXML
    private TextField update_Name;

    @FXML
    private TextField update_PhoneNumber;

    @FXML
    private Label user_Birthday;

    @FXML
    private AnchorPane user_DataForm;

    @FXML
    private Label user_Email;

    @FXML
    private ImageView user_Image;

    @FXML
    private Label user_Name;

    @FXML
    private Label user_PhoneNumber;

    @FXML
    private Button user_UpdateBtn;

    @FXML
    private AnchorPane user_UpdateForm;
    
//-------------------------------------------------------------------------    
    
    private Alert alert;
    
    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    
    private Image image;
    
    Integer userID;
	String userUsername;
	String userPassword;
	String userPhonenumber;
	String userBirthday;
	String userEmail;
	String userPath;
    
    public void selectData() {
    	try {
    		String phone = data.phonenumber;
    		String selectData = "SELECT * FROM user_data WHERE phonenumber = '" + phone + "'";
    		connect = database.connectDB();
    		statement = connect.prepareStatement(selectData);
            result = statement.executeQuery(selectData);
            
            while (result.next()) {
            	userID = result.getInt("id");
            	userUsername = result.getString("username");
            	userPassword = result.getString("password");
            	userPhonenumber = result.getString("phonenumber");
            	userBirthday = result.getString("birthday");
            	userEmail = result.getString("email");
            	userPath = result.getString("image");
            }
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    	}
    }
    
    public void chatBtn() {
    	ct_ChatForm.setVisible(true);
    	ct_UserForm.setVisible(false);
    	ct_FriendForm.setVisible(false);
    	ct_SettingForm.setVisible(false);
    }
    
    public void userBtn() {
    	ct_UserForm.setVisible(true);
    	ct_ChatForm.setVisible(false);
    	ct_FriendForm.setVisible(false);
    	ct_SettingForm.setVisible(false);
    	user_UpdateForm.setVisible(false);
    	user_DataForm.setVisible(true);
    }
    
    public void updateBtn() {
    	user_UpdateForm.setVisible(true);
    	user_DataForm.setVisible(false);
    }
    
    public void friendBtn() {
    	ct_FriendForm.setVisible(true);
    	ct_ChatForm.setVisible(false);
    	ct_UserForm.setVisible(false);
    	ct_SettingForm.setVisible(false);
    }
    
    public void settingBtn() {
    	ct_SettingForm.setVisible(true);
    	ct_ChatForm.setVisible(false);
    	ct_UserForm.setVisible(false);
    	ct_FriendForm.setVisible(false);

    	account_Form.setVisible(false);
    	notification_Form.setVisible(false);
    	data_Form.setVisible(false);
    }
    
    public void accountBtn() {
    	account_Form.setVisible(true);
    	notification_Form.setVisible(false);
    	data_Form.setVisible(false);
    	
    	account_MenuForm.setVisible(true);
    	account_ChangepassForm.setVisible(false);
    	account_DeleteForm.setVisible(false);
    }
    
    public void changepasstBtn() {
    	account_ChangepassForm.setVisible(true);
    	account_DeleteForm.setVisible(false);
    }
    
    public void deletetBtn() {
    	account_DeleteForm.setVisible(true);
    	account_ChangepassForm.setVisible(false);
    }
    
    public void dataBtn() {
    	data_Form.setVisible(true);
    	account_Form.setVisible(false);
    	notification_Form.setVisible(false);
    }
    
    public void notificationBtn() {
    	notification_Form.setVisible(true);
    	data_Form.setVisible(false);
    	account_Form.setVisible(false);
    }
    
    public void importUserImageBtn() {
    	FileChooser openFile = new FileChooser();
    	openFile.getExtensionFilters().add(new ExtensionFilter("Open image file", "*png", "*jpg"));
    	
    	File file = openFile.showOpenDialog(main_Form.getScene().getWindow());
    	if(file != null) {
    		data.path = file.getAbsolutePath();
    		image = new Image(file.toURI().toString(), 160, 150, false, true);
    		update_Image.setImage(image);
    	}
    }
    
    public void update_ConfirmBtn() {
    	selectData();
    	
    	if(update_Name.getText().isEmpty() && update_PhoneNumber.getText().isEmpty() && update_Birthday.getText().isEmpty() && update_Email.getText().isEmpty() && data.path == null) {
    		alert = new Alert(AlertType.ERROR);
			alert.setTitle("Thông báo lỗi");
			alert.setHeaderText(null);
			alert.setContentText("Nhập vào ô trống!");
			alert.showAndWait();
    	}
    	else {
    		if(!update_PhoneNumber.getText().isEmpty()) {
    			String checkPhoneNumber = "SELECT phonenumber FROM user_data WHERE phonenumber = '" + update_PhoneNumber.getText() + "'";
    			connect = database.connectDB();
    			
    			try {
    				statement = connect.createStatement();
    				result = statement.executeQuery(checkPhoneNumber);
    				
    				if(result.next()) {
    					alert = new Alert(AlertType.ERROR);
    					alert.setTitle("Thông báo lỗi");
    					alert.setHeaderText(null);
    					alert.setContentText("Số điện thoại đã tồn tại!");
    					alert.showAndWait();
    				}
    				else {
    					String updateData = "UPDATE user_data SET phonenumber = '" + update_PhoneNumber.getText() + "' WHERE id = '" + userID + "'";
    					prepare = connect.prepareStatement(updateData);
    					prepare.executeUpdate();
    				}
    			}
    			catch(Exception e) {e.printStackTrace();}
    		}
    		if(!update_Name.getText().isEmpty()) {
    			try {    			
    				String updateData = "UPDATE user_data SET username = '" + update_Name.getText() + "' WHERE id = '" + userID + "'";
    				connect = database.connectDB();
    				prepare = connect.prepareStatement(updateData);
    				prepare.executeUpdate();
    			}
    			catch(Exception e) {e.printStackTrace();}
    		}
    		if(!update_Birthday.getText().isEmpty()) {
    			try {    			
    				String updateData = "UPDATE user_data SET birthday = '" + update_Birthday.getText() + "' WHERE id = '" + userID + "'";
    				connect = database.connectDB();
    				prepare = connect.prepareStatement(updateData);
    				prepare.executeUpdate();
    			}
    			catch(Exception e) {e.printStackTrace();}
    		}
    		if(!update_Email.getText().isEmpty()) {
    			try {    			
    				String updateData = "UPDATE user_data SET email = '" + update_Email.getText() + "' WHERE id = '" + userID + "'";
    				connect = database.connectDB();
    				prepare = connect.prepareStatement(updateData);
    				prepare.executeUpdate();
    			}
    			catch(Exception e) {e.printStackTrace();}
    		}
    		if(data.path != null){
    			String path = data.path;
    			path = path.replace("\\", "\\\\");
    			try {    			
    				String updateData = "UPDATE user_data SET image = '" + path + "' WHERE id = '" + userID + "'";
    				connect = database.connectDB();
    				prepare = connect.prepareStatement(updateData);
    				prepare.executeUpdate();

    				update_ClearBtn();
        			
        			alert = new Alert(AlertType.INFORMATION);
        			alert.setTitle("Thông báo");
        			alert.setHeaderText(null);
        			alert.setContentText("Cập nhật thành công!");
        			alert.showAndWait();
        			
        			user_UpdateForm.setVisible(false);
        	    	user_DataForm.setVisible(true);
    			}
    			catch(Exception e) {e.printStackTrace();}
    		}
    		else {
    			alert = new Alert(AlertType.INFORMATION);
    			alert.setTitle("Thông báo");
    			alert.setHeaderText(null);
    			alert.setContentText("Cập nhật thành công!");
    			alert.showAndWait();
    			
    			update_ClearBtn();
    			
    			user_UpdateForm.setVisible(false);
    	    	user_DataForm.setVisible(true);
    		}
    	}
    }
    
    public void update_ClearBtn() {
    	update_PhoneNumber.setText("");
		update_Name.setText("");
		update_Birthday.setText("");
		update_Email.setText("");
		data.path = null;
		update_Image.setImage(null);
    }
    
    public void update_CancleBtn() {
    	alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Thông báo xác nhận");
		alert.setHeaderText(null);
		alert.setContentText("Bạn có muốn hủy cập nhật thông tin cá nhân?");
		Optional<ButtonType> option = alert.showAndWait();
    	
		if(option.get().equals(ButtonType.OK)) {
			user_UpdateForm.setVisible(false);
	    	user_DataForm.setVisible(true);
		}
    }
    
    public void changepass_ConfirmBtn() {
    	if(changepass_PhoneNumber.getText().isEmpty() || changepass_OldPass.getText().isEmpty() || changepass_NewPass.getText().isEmpty() || changepass_ReNewPass.getText().isEmpty()) {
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
				prepare.setString(1, changepass_PhoneNumber.getText());
				prepare.setString(2, changepass_OldPass.getText());
				result = prepare.executeQuery();
				
				if(result.next()) {
					if(changepass_NewPass.getText().length() < 8) {
	    				alert = new Alert(AlertType.ERROR);
	    	    		alert.setTitle("Thông báo lỗi");
	    	    		alert.setHeaderText(null);
	    	    		alert.setContentText("Mật khẩu ít nhất 8 ký tự!");
	    	    		alert.showAndWait();
					}
					else if(changepass_NewPass.getText().equals(changepass_OldPass.getText())) {
	    				alert = new Alert(AlertType.ERROR);
	    	    		alert.setTitle("Thông báo lỗi");
	    	    		alert.setHeaderText(null);
	    	    		alert.setContentText("Mật khẩu mới trùng với mật khẩu cũ!");
	    	    		alert.showAndWait();
					}
					else if(!changepass_NewPass.getText().equals(changepass_ReNewPass.getText())) {
	    				alert = new Alert(AlertType.ERROR);
	    	    		alert.setTitle("Thông báo lỗi");
	    	    		alert.setHeaderText(null);
	    	    		alert.setContentText("Mật khẩu nhập lại không trùng khớp!");
	    	    		alert.showAndWait();
					}
					else {						
						String updateData = "UPDATE user_data SET password = '" + changepass_NewPass.getText() + "' WHERE id = '" + userID + "'";
						prepare = connect.prepareStatement(updateData);
						prepare.executeUpdate();
						
						alert = new Alert(AlertType.INFORMATION);
						alert.setTitle("Thông báo");
						alert.setHeaderText(null);
						alert.setContentText("Thay đổi mật khẩu thành công!");
						alert.showAndWait();
						
						changepass_PhoneNumber.setText("");
						changepass_OldPass.setText("");
						changepass_NewPass.setText("");
						changepass_ReNewPass.setText("");
						
						Parent root = FXMLLoader.load(getClass().getResource("loginDesign.fxml"));
						Stage stage = new Stage();
						Scene scene = new Scene(root);
						stage.setTitle("Chat Application");
						stage.setMinWidth(600);
						stage.setMinHeight(400);
						stage.setScene(scene);
						stage.show();
						ln_LogoutBtn.getScene().getWindow().hide();
					}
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
    
    public void delete_ConfirmBtn() {
    	if(delete_PhoneNumber.getText().isEmpty() || delete_Password.getText().isEmpty()) {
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
				prepare.setString(1, delete_PhoneNumber.getText());
				prepare.setString(2, delete_Password.getText());
				result = prepare.executeQuery();
				
				if(result.next()) {
					alert = new Alert(AlertType.CONFIRMATION);
					alert.setTitle("Thông báo xác nhận");
					alert.setHeaderText(null);
					alert.setContentText("Bạn chắc chắn muốn xóa tài khoản?");
					Optional<ButtonType> option = alert.showAndWait();
			    	
					if(option.get().equals(ButtonType.OK)) {
						String deleteData = "DELETE FROM user_data WHERE id = '" + userID + "'";
						prepare = connect.prepareStatement(deleteData);
						prepare.executeUpdate();
						
						alert = new Alert(AlertType.INFORMATION);
						alert.setTitle("Thông báo");
						alert.setHeaderText(null);
						alert.setContentText("Xóa tài khoản thành công!");
						alert.showAndWait();
						
						delete_PhoneNumber.setText("");
						delete_Password.setText("");
						
						Parent root = FXMLLoader.load(getClass().getResource("loginDesign.fxml"));
						Stage stage = new Stage();
						Scene scene = new Scene(root);
						stage.setTitle("Chat Application");
						stage.setMinWidth(600);
						stage.setMinHeight(400);
						stage.setScene(scene);
						stage.show();
						ln_LogoutBtn.getScene().getWindow().hide();
					}
					else {
						alert = new Alert(AlertType.ERROR);
						alert.setTitle("Thông báo lỗi");
						alert.setHeaderText(null);
						alert.setContentText("Xóa tài khoản thất bại!");
						alert.showAndWait();
					}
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
    
    public void displayUser() {
    	selectData();
    	if(userUsername != null) {
    		user_Name.setText(userUsername);
    	}
    	if(userPhonenumber != null) {
    		user_PhoneNumber.setText(userPhonenumber);
    	}
    	if(userBirthday != null) {
    		user_Birthday.setText(userBirthday);
    	}
    	if(userEmail != null) {
    		user_Email.setText(userEmail);
    	}
    	if(userPath != null) {    		
    		String path = "File:" + userPath;
    		image = new Image(path, 160, 150, false, true);
    		user_Image.setImage(image);
    	}
    }
    
    public void displayUsername() {
    	selectData();
    	ln_NameLable.setText(userUsername);
    }
	
	public void logoutBtn() {
		try {
			alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Thông báo xác nhận");
			alert.setHeaderText(null);
			alert.setContentText("Bạn có muốn đăng xuất khỏi cuộc trò chuyện?");
			Optional<ButtonType> option = alert.showAndWait();
			
			if(option.get().equals(ButtonType.OK)) {
				Parent root = FXMLLoader.load(getClass().getResource("loginDesign.fxml"));
				Stage stage = new Stage();
				Scene scene = new Scene(root);
				stage.setTitle("Chat Application");
				stage.setMinWidth(600);
				stage.setMinHeight(400);
				stage.setScene(scene);
				stage.show();
				ln_LogoutBtn.getScene().getWindow().hide();
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void exit() {
		try {
			Parent root = FXMLLoader.load(getClass().getResource("loginDesign.fxml"));
			Stage stage = new Stage();
			Scene scene = new Scene(root);
			stage.setTitle("Chat Application");
			stage.setMinWidth(600);
			stage.setMinHeight(400);
			stage.setScene(scene);
			stage.show();
			ln_LogoutBtn.getScene().getWindow().hide();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		displayUsername();
		displayUser();
	}
}