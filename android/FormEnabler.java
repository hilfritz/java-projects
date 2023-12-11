import android.view.View;
import android.view.ViewGroup;

public interface FormEnabled {
    void enableForms();
    void disableForms();
}

public class FormEnableImpl implements FormEnabled {

    private final Runnable runOnUiThread;
    private final int rootViewId;

    public FormEnableImpl(int rootViewId, Runnable runOnUiThread) {
        this.rootViewId = rootViewId;
        this.runOnUiThread = runOnUiThread;
    }

    @Override
    public void enableForms() {
        runOnUiThread.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                View rootView = runOnUiThread.findViewById(rootViewId);
                if (rootView != null && rootView instanceof ViewGroup) {
                    enableFormsRecursively((ViewGroup) rootView);
                }
            }
        });
    }

    @Override
    public void disableForms() {
        runOnUiThread.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                View rootView = runOnUiThread.findViewById(rootViewId);
                if (rootView != null && rootView instanceof ViewGroup) {
                    disableFormsRecursively((ViewGroup) rootView);
                }
            }
        });
    }

    private void enableFormsRecursively(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childView = viewGroup.getChildAt(i);
            if (childView instanceof ViewGroup) {
                enableFormsRecursively((ViewGroup) childView);
            } else {
                // Check if the view has an "enable" property (you can customize this logic)
                if (childView.isEnabled()) {
                    runOnUiThread.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            childView.setEnabled(true);
                        }
                    });
                }
            }
        }
    }

    private void disableFormsRecursively(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childView = viewGroup.getChildAt(i);
            if (childView instanceof ViewGroup) {
                disableFormsRecursively((ViewGroup) childView);
            } else {
                // Check if the view has an "enable" property (you can customize this logic)
                if (childView.isEnabled()) {
                    runOnUiThread.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            childView.setEnabled(false);
                        }
                    });
                }
            }
        }
    }
}

// In your activity or fragment:
public class YourActivityOrFragment extends Activity {

    private FormEnabled formEnabled;

    // Your activity or fragment code here

    private void init() {
        int rootViewId = R.id.your_root_view_id; // Replace with your actual root view id
        Runnable runOnUiThread = this::runOnUiThread;
        formEnabled = new FormEnableImpl(rootViewId, runOnUiThread);
    }

    // You can now call formEnabled.enableForms() and formEnabled.disableForms()
}
