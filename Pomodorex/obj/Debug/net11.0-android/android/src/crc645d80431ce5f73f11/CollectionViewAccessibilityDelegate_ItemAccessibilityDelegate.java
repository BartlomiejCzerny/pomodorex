package crc645d80431ce5f73f11;


public class CollectionViewAccessibilityDelegate_ItemAccessibilityDelegate
	extends androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.ItemDelegate
	implements
		mono.android.IGCUserPeer
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_onInitializeAccessibilityNodeInfo:(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V:GetOnInitializeAccessibilityNodeInfo_Landroid_view_View_Landroidx_core_view_accessibility_AccessibilityNodeInfoCompat_Handler\n" +
			"";
		mono.android.Runtime.register ("Microsoft.Maui.Controls.Handlers.Items.CollectionViewAccessibilityDelegate+ItemAccessibilityDelegate, Microsoft.Maui.Controls", CollectionViewAccessibilityDelegate_ItemAccessibilityDelegate.class, __md_methods);
	}

	public CollectionViewAccessibilityDelegate_ItemAccessibilityDelegate (androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate p0)
	{
		super (p0);
		if (getClass () == CollectionViewAccessibilityDelegate_ItemAccessibilityDelegate.class) {
			mono.android.TypeManager.Activate ("Microsoft.Maui.Controls.Handlers.Items.CollectionViewAccessibilityDelegate+ItemAccessibilityDelegate, Microsoft.Maui.Controls", "AndroidX.RecyclerView.Widget.RecyclerViewAccessibilityDelegate, Xamarin.AndroidX.RecyclerView", this, new java.lang.Object[] { p0 });
		}
	}

	public void onInitializeAccessibilityNodeInfo (android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1)
	{
		n_onInitializeAccessibilityNodeInfo (p0, p1);
	}

	private native void n_onInitializeAccessibilityNodeInfo (android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1);

	private java.util.ArrayList refList;
	public void monodroidAddReference (java.lang.Object obj)
	{
		if (refList == null)
			refList = new java.util.ArrayList ();
		refList.add (obj);
	}

	public void monodroidClearReferences ()
	{
		if (refList != null)
			refList.clear ();
	}
}
