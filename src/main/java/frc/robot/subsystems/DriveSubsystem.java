package frc.robot.subsystems;

import edu.wpi.first.wpilibj.drive.MecanumDrive;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IDConstants;
public class DriveSubsystem extends SubsystemBase {
 
/*Set ID's  
 No idea if were using neos but its probably gonna end up being Cims and Talon SRX's.......
 */
  private final SparkMax frontLeft  =  new SparkMax(IDConstants.MecanumFrontLeft,   MotorType.kBrushless);
  private final SparkMax rearLeft   =  new SparkMax(IDConstants.MecanumRearLeft,     MotorType.kBrushless);
  private final SparkMax frontRight =  new SparkMax(IDConstants.MecanumFrontRight, MotorType.kBrushless);
  private final SparkMax rearRight  =  new SparkMax(IDConstants.MecanumRearRight,   MotorType.kBrushless);


  private final MecanumDrive drive =
      new MecanumDrive(frontLeft::set, rearLeft::set, frontRight::set, rearRight::set);

  public DriveSubsystem() {
    // will need to check these based on our robot when its done
   SparkMaxConfig InvertedConfig = new SparkMaxConfig();
InvertedConfig.inverted(true);

frontRight.configure(InvertedConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
rearRight.configure(InvertedConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    
  }

  
   // Drive method for a mecanum robot
 
  public void drive(double ySpeed, double xSpeed, double rot) {
    drive.driveCartesian(ySpeed, xSpeed, rot);
  }

//Stop motor function
  public void stop() {
    drive.stopMotor();
  }
}