package cncware.techiteasy.dtos;

import java.util.List;

public class TelevisionOutputDto {

    public long id;
    public String type;
    public String brand;
    public String name;
    public double price;
    public double availableSize;
    public int refreshRate;
    public String screenType;
    public String screenQuality;
    public boolean smartTv;
    public boolean wifi;
    public boolean voiceControl;
    public boolean hdr;
    public boolean bluetooth;
    public boolean ambiLight;
    public int originalStock;
    public int sold;
    public RemoteControllerOutputDto remoteController;
    public CiModuleOutputDto ciModule;
    public List<WallBracketOutputDto> wallBrackets;

}
