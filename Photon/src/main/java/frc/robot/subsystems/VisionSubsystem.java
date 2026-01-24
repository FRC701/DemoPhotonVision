// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonTrackedTarget;

import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class VisionSubsystem extends SubsystemBase {
  double yaw;
  double skew;
  double area;
  int TargetID;
  PhotonCamera limelight;
  /** Creates a new VisionSubsystem. */
  public VisionSubsystem() {
    limelight = new PhotonCamera("PhotonTesting");
  }

  

  private void getCameraResults(){
    var result = limelight.getLatestResult();
    PhotonTrackedTarget target = result.getBestTarget();
    yaw = target.getPitch();
    area = target.getArea();
    skew = target.getSkew();
    TargetID = target.getFiducialId();
    //List<PhotonTrackedTarget> targets = result.getTargets();
    // Transform2d pose = target.getBestCameraToTarget();
  }

  @Override
  public void periodic() {
    getCameraResults();
    SmartDashboard.putNumber("yaw", yaw);
    SmartDashboard.putNumber("area", area);
    SmartDashboard.putNumber("skew", skew);
    SmartDashboard.putNumber("TagID", TargetID);
    // This method will be called once per scheduler run
  }
}
