package org.firstinspires.ftc.teamcode.subsystems;



import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;
public class Vision {

    private VisionPortal vp;
    private AprilTagProcessor aprilTag;
    private List<WebcamName> cameras;

    public Vision() {

    }

    //idk what this is for but i kept it just in case?
    public void initCams(HardwareMap hw) {
        cameras = hw.getAll(WebcamName.class);
    }
    public List<WebcamName> getCameras() {
        return cameras;
    }
    public String initAprilTagProcessor() {
        // thingy to procces the tags
        try{
            aprilTag = new AprilTagProcessor.Builder()
                    .setDrawTagID(true)
                    .setDrawTagOutline(true)
                    .setDrawAxes(true)
                    .build();
        } catch (Exception e) {
            return e.getMessage();
        }

        return "Sucsess";
    }
    public void closeVisionPortal() {
        if (vp != null) {
            vp.close();
        }
    }
    public String initVisionPortal(HardwareMap hw){
        try {
            WebcamName mainCamera = hw.get(WebcamName.class, "KirbyCam");
            try {
                vp = new VisionPortal.Builder()
                        .setCamera(mainCamera)
                        .enableLiveView(true)
                        .addProcessor(aprilTag)
                        .build();
                return "Sucess";
            }
            // me when cam setup fails :(
            catch (Exception evilllError2) {
                return "VisionPortal building failed: " + evilllError2.getMessage();
            }
        } catch (Exception evilllError) {
            return "Camera not here: " + evilllError.getMessage();
        }
    }
    public Enum<VisionPortal.CameraState> getCameraState() {
        return vp.getCameraState(); 
    }
    public List<AprilTagDetection> scanAprilTags() {
        // get the tags
        List<AprilTagDetection> detections = aprilTag.getDetections();
        return detections;
    }
}
