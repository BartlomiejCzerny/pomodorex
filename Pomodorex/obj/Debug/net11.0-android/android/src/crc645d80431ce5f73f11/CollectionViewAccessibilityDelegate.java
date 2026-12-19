package crc645d80431ce5f73f11;


public class CollectionViewAccessibilityDelegate
	extends androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
	implements
		mono.android.IGCUserPeer
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_getItemDelegate:()Landroidx/core/view/AccessibilityDelegateCompat;:GetGetItemDelegateHandler\n" +
			"n_onInitializeAccessibilityNodeInfo:(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V:GetOnInitializeAccessibilityNodeInfo_Landroid_view_View_Landroidx_core_view_accessibility_AccessibilityNodeInfoCompat_Handler\n" +
			"n_onInitializeAccessibilityEvent:(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V:GetOnInitializeAccessibilityEvent_Landroid_view_View_Landroid_view_accessibility_AccessibilityEvent_Handler\n" +
			"";
		mono.android.Runtime.register ("Microsoft.Maui.Controls.Handlers.Items.CollectionViewAccessibilityDelegate, Microsoft.Maui.Controls", CollectionViewAccessibilityDelegate.class, __md_methods);
	}

	public CollectionViewAccessibilityDelegate (androidx.recyclerview.widget.RecyclerView p0)
	{
		super (p0);
		if (getClass () == CollectionViewAccessibilityDelegate.class) {
			mono.android.TypeManager.Activate ("Microsoft.Maui.Controls.Handlers.Items.CollectionViewAccessibilityDelegate, Microsoft.Maui.Controls", "AndroidX.RecyclerView.Widget.RecyclerView, Xamarin.AndroidX.RecyclerView", this, new java.lang.Object[] { p0 });
		}
	}

	public androidx.core.view.AccessibilityDelegateCompat getItemDelegate ()
	{
		return n_getItemDelegate ();
	}

	private native androidx.core.view.AccessibilityDelegateCompat n_getItemDelegate ();

	public void onInitializeAccessibilityNodeInfo (android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1)
	{
		n_onInitializeAccessibilityNodeInfo (p0, p1);
	}

	private native void n_onInitializeAccessibilityNodeInfo (android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1);

	public void onInitializeAccessibilityEvent (android.view.View p0, android.view.accessibility.AccessibilityEvent p1)
	{
		n_onInitializeAccessibilityEvent (p0, p1);
	}

	private native void n_onInitializeAccessibilityEvent (android.view.View p0, android.view.accessibility.AccessibilityEvent p1);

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
