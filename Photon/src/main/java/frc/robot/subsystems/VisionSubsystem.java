// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import org.photonvision.PhotonCamera;
import org.photonvision.PhotonPoseEstimator;
import org.photonvision.PhotonUtils;
import org.photonvision.targeting.PhotonTrackedTarget;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class VisionSubsystem extends SubsystemBase {
  double yaw;
  double skew;
  double area;
  int TargetID;
  private AprilTagFieldLayout mAprilTagFieldLayout = 
    AprilTagFields.k2026RebuiltAndymark.loadAprilTagLayoutField();

  public static final Transform3d kRobotToCam =
                new Transform3d(new Translation3d(0, 0.0, 0), new Rotation3d(0, 0, 0));
// need to change to where it is on robot 
  PhotonPoseEstimator photonEstimator;
  PhotonCamera limelight;
  /** Creates a new VisionSubsystem. */
  public VisionSubsystem() {
    photonEstimator = new PhotonPoseEstimator(mAprilTagFieldLayout, kRobotToCam);

    limelight = new PhotonCamera("PhotonTesting");
  }

  public double getDistance() {
    double distance;
    if (result.hasTargets()) {
      distance =
          (Constants.VisionConstants.kTargetHeightMeters
                  - Constants.VisionConstants.kCameraHeightMeters)
              / Math.tan(
                       mCameraResult.getBestTarget().getPitch());
    } else {
      distance = 0;
    }
    return distance;
  }



  private void getCameraResults(){
    
    //List<PhotonTrackedTarget> targets = result.getTargets();
    // Transform2d pose = target.getBestCameraToTarget();
  }

  @Override
  public void periodic() {
    var result = limelight.getLatestResult();
    PhotonTrackedTarget target = result.getBestTarget();
    yaw = target.getPitch();
    area = target.getArea();
    skew = target.getSkew();
    TargetID = target.getFiducialId();
    getCameraResults();
    SmartDashboard.putNumber("yaw", yaw);
    SmartDashboard.putNumber("area", area);
    SmartDashboard.putNumber("skew", skew);
    SmartDashboard.putNumber("TagID", TargetID);
    // This method will be called once per scheduler run
  }
}
