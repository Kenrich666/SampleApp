package com.keenon.peanut.sample.chassis;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;

import com.keenon.peanut.sample.R;
import com.keenon.peanut.sample.util.BaseActivity;
import com.keenon.peanut.sample.util.PrintLnLog;
import com.keenon.sdk.component.gating.callback.DoorListener;
import com.keenon.sdk.component.gating.data.Faults;
import com.keenon.sdk.component.gating.data.GatingType;
import com.keenon.sdk.component.gating.manager.Door;
import com.keenon.sdk.component.gating.manager.PeanutDoor;
import com.keenon.sdk.component.gating.state.GatingState;
import com.keenon.sdk.external.IDataCallback;
import com.keenon.sdk.external.PeanutSDK;
import com.keenon.sdk.hedera.model.ApiError;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class DoorDemo extends BaseActivity{

    private static final String TAG = DoorDemo.class.getSimpleName();
    @BindView(R.id.tv_api_log)
    TextView tvApiLog;
    @BindView(R.id.sv_api_log)
    ScrollView svApiLog;
    private StringBuilder sb = new StringBuilder();
    private boolean door0,door1,door2,door3;
    private boolean fan0,fan1,fan2,fan3;
    private static final int DOOR_ID_0 = 0;
    private static final int DOOR_ID_1 = 1;
    private static final int DOOR_ID_2 = 2;
    private static final int DOOR_ID_3 = 3;

    private static final int FAN_ID_0 = 0;
    private static final int FAN_ID_1 = 1;
    private static final int FAN_ID_2 = 2;
    private static final int FAN_ID_3 = 3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_door);
        ButterKnife.bind(this);
        setButtonBack();
        initData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    private void initData() {
        PeanutDoor.getInstance().setDoorType(Door.SET_TYPE_AUTO, "keenon", new DoorListener() {
            @Override
            public void onFault(Faults faults, int i) {

            }

            @Override
            public void onStateChange(int i, int i1) {

            }

            @Override
            public void onTypeChange(GatingType gatingType) {

            }

            @Override
            public void onTypeSetting(boolean b) {

            }

            @Override
            public void onError(int i) {

            }
        });
    }

    @OnClick({R.id.btn_door1, R.id.btn_door2,
            R.id.btn_door3, R.id.btn_door4,
            R.id.btn_fan1, R.id.btn_fan2,
            R.id.btn_fan3, R.id.btn_fan4})
    public void onViewClicked(View view) {
        switch (view.getId()) {

            case R.id.btn_door1:
                door0 = !door0;
                controlDoor(DOOR_ID_0,door0);
                break;
            case R.id.btn_door2:
                door1 = !door1;
                controlDoor(DOOR_ID_1,door1);
                break;
            case R.id.btn_door3:
                door2 = !door2;
                controlDoor(DOOR_ID_2,door2);
                break;
            case R.id.btn_door4:
                door3 = !door3;
                controlDoor(DOOR_ID_3,door3);
                break;
            case R.id.btn_fan1:
                fan0 = !fan0;
                controlFan(FAN_ID_0, fan0);
                break;
            case R.id.btn_fan2:
                fan1 = !fan1;
                controlFan(FAN_ID_1, fan1);
                break;
            case R.id.btn_fan3:
                fan2 = !fan2;
                controlFan(FAN_ID_2, fan2);
                break;
            case R.id.btn_fan4:
                fan3 = !fan3;
                controlFan(FAN_ID_3, fan3);
                break;

        }
    }

    private void controlFan(int doorId,boolean isOpen) {
        if (isOpen) {
            PeanutSDK.getInstance().door().openFan(new IDataCallback() {
                @Override
                public void success(String s) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "openFan success :" + doorId);
                }

                @Override
                public void error(ApiError apiError) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "openFan error :" + doorId);
                }
            },doorId);
        } else{
            PeanutSDK.getInstance().door().closeFan(new IDataCallback() {
                @Override
                public void success(String s) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "closeFan success :" + doorId);
                }

                @Override
                public void error(ApiError apiError) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "closeFan error :" + doorId);
                }
            },doorId);
        }

    }

    private void controlDoor(int doorId,boolean isOpen) {
        if (isOpen) {
            PeanutSDK.getInstance().door().open(new IDataCallback() {
                @Override
                public void success(String s) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "openDoor success :" + doorId);
                }

                @Override
                public void error(ApiError apiError) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "openDoor error :" + doorId);
                }
            },doorId);
        } else{
            PeanutSDK.getInstance().door().close(new IDataCallback() {
                @Override
                public void success(String s) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "closeDoor success :" + doorId);
                }

                @Override
                public void error(ApiError apiError) {
                    PrintLnLog.d(DoorDemo.this, tvApiLog, svApiLog, sb, "closeDoor error :" + doorId);
                }
            },doorId);
        }

    }


}
