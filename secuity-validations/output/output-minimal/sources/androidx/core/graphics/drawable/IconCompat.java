package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f971k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    Object f973b;

    /* renamed from: j, reason: collision with root package name */
    public String f981j;

    /* renamed from: a, reason: collision with root package name */
    public int f972a = -1;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f974c = null;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f975d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f976e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f977f = 0;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f978g = null;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f979h = f971k;

    /* renamed from: i, reason: collision with root package name */
    public String f980i = null;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return b.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e5) {
                Log.e("IconCompat", "Unable to get icon resource", e5);
                return 0;
            } catch (NoSuchMethodException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            } catch (InvocationTargetException e7) {
                Log.e("IconCompat", "Unable to get icon resource", e7);
                return 0;
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }
    }

    private static String d(int i5) {
        switch (i5) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int a() {
        int i5 = this.f972a;
        if (i5 == -1) {
            return a.a(this.f973b);
        }
        if (i5 == 2) {
            return this.f976e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public void b() {
        this.f979h = PorterDuff.Mode.valueOf(this.f980i);
        switch (this.f972a) {
            case -1:
                Parcelable parcelable = this.f975d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f973b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f975d;
                if (parcelable2 != null) {
                    this.f973b = parcelable2;
                    return;
                }
                byte[] bArr = this.f974c;
                this.f973b = bArr;
                this.f972a = 3;
                this.f976e = 0;
                this.f977f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f974c, Charset.forName("UTF-16"));
                this.f973b = str;
                if (this.f972a == 2 && this.f981j == null) {
                    this.f981j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f973b = this.f974c;
                return;
        }
    }

    public void c(boolean z4) {
        this.f980i = this.f979h.name();
        switch (this.f972a) {
            case -1:
                if (z4) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f975d = (Parcelable) this.f973b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z4) {
                    this.f975d = (Parcelable) this.f973b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f973b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f974c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f974c = ((String) this.f973b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f974c = (byte[]) this.f973b;
                return;
            case 4:
            case 6:
                this.f974c = this.f973b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public String toString() {
        if (this.f972a == -1) {
            return String.valueOf(this.f973b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(d(this.f972a));
        switch (this.f972a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f973b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f973b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f981j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(a())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f976e);
                if (this.f977f != 0) {
                    sb.append(" off=");
                    sb.append(this.f977f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f973b);
                break;
        }
        if (this.f978g != null) {
            sb.append(" tint=");
            sb.append(this.f978g);
        }
        if (this.f979h != f971k) {
            sb.append(" mode=");
            sb.append(this.f979h);
        }
        sb.append(")");
        return sb.toString();
    }
}
