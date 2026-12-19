package crc64e1fb321c08285b90;


public class ShellRenderer_ShellItemInsetsCallbacks
	extends androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
	implements
		mono.android.IGCUserPeer
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_onFragmentResumed:(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V:GetOnFragmentResumed_Landroidx_fragment_app_FragmentManager_Landroidx_fragment_app_Fragment_Handler\n" +
			"";
		mono.android.Runtime.register ("Microsoft.Maui.Controls.Handlers.Compatibility.ShellRenderer+ShellItemInsetsCallbacks, Microsoft.Maui.Controls", ShellRenderer_ShellItemInsetsCallbacks.class, __md_methods);
	}

	public ShellRenderer_ShellItemInsetsCallbacks ()
	{
		super ();
		if (getClass () == ShellRenderer_ShellItemInsetsCallbacks.class) {
			mono.android.TypeManager.Activate ("Microsoft.Maui.Controls.Handlers.Compatibility.ShellRenderer+ShellItemInsetsCallbacks, Microsoft.Maui.Controls", "", this, new java.lang.Object[] {  });
		}
	}

	public void onFragmentResumed (androidx.fragment.app.FragmentManager p0, androidx.fragment.app.Fragment p1)
	{
		n_onFragmentResumed (p0, p1);
	}

	private native void n_onFragmentResumed (androidx.fragment.app.FragmentManager p0, androidx.fragment.app.Fragment p1);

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
