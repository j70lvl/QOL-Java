package qol.utils;

import static arc.Core.bundle;
import static arc.Core.settings;
import static mindustry.Vars.ui;

import arc.Core;
import arc.func.Cons;
import arc.struct.ObjectMap;
import mindustry.Vars;

public class Data {
    private static final String pref = Vars.mods.getMod(qol.Launcher.class).meta.name + '.';

    private static ObjectMap<String, Cons<Boolean>> booleanMap = new ObjectMap<>();
    private static ObjectMap<String, Cons<Integer>> integerMap = new ObjectMap<>();
    private static ObjectMap<String, Cons<String>> stringMap = new ObjectMap<>();
    private static ObjectMap<String, Cons<Float>> floatMap = new ObjectMap<>();
    private static ObjectMap<String, Runnable> actionsMap = new ObjectMap<>();

    public static void init() {
        ui.settings.shown(() -> {
            ObjectMap<String, Object> saved = new ObjectMap<>();

            for (String key : actionsMap.keys()) saved.put(key, settings.get(key, null));
            for (String key : booleanMap.keys()) saved.put(key, settings.getBool(key));
            for (String key : integerMap.keys()) saved.put(key, settings.getInt(key));
            for (String key : stringMap.keys()) saved.put(key, settings.getString(key));
            for (String key : floatMap.keys()) saved.put(key, settings.getFloat(key));

            new Runnable() {
                @Override public void run() {
                    if (ui.settings.isShown()) Core.app.post(this);

                    for (String key : actionsMap.keys()) {
                        if (!saved.get(key).equals(settings.get(key, null))) {
                            actionsMap.get(key).run();
                            saved.put(key, settings.get(key, null));
                        }
                    }

                    for (String key : booleanMap.keys()) {
                        if (!saved.get(key).equals(settings.getBool(key))) {
                            booleanMap.get(key).get(settings.getBool(key));
                            saved.put(key, settings.get(key, null));
                        }
                    }

                    for (String key : integerMap.keys()) {
                        if (!saved.get(key).equals(settings.getInt(key))) {
                            integerMap.get(key).get(settings.getInt(key));
                            saved.put(key, settings.get(key, null));
                        }
                    }

                    for (String key : stringMap.keys()) {
                        if (!saved.get(key).equals(settings.getString(key))) {
                            stringMap.get(key).get(settings.getString(key));
                            saved.put(key, settings.get(key, null));
                        }
                    }

                    for (String key : floatMap.keys()) {
                        if (!saved.get(key).equals(settings.getFloat(key))) {
                            floatMap.get(key).get(settings.getFloat(key));
                            saved.put(key, settings.get(key, null));
                        }
                    }
                }
            }.run();

        });
    }

    public static String bundle(String key) {
        return bundle.get(pref + key);
    }

    public static boolean enabled(String key) {
        return settings.getBool(pref + key);
    }

    public static String withPref(String key) {
        return pref + key;
    }

    public static String deletePref(String name) {
        return name.substring(pref.length());
    }

    public static void onChangeBool  (String name, Cons<Boolean> listener) { booleanMap.put(pref + name, listener); }
    public static void onChangeInt   (String name, Cons<Integer> listener) { integerMap.put(pref + name, listener); }
    public static void onChangeString(String name, Cons<String>  listener) { stringMap.put (pref + name, listener); }
    public static void onChangeFloat (String name, Cons<Float>   listener) { floatMap.put  (pref + name, listener); }
    public static void onChange      (String name, Runnable      listener) { actionsMap.put(pref + name, listener); }

    public static void put(String key, String  val) { settings.put(pref + key, val); }
    public static void put(String key, boolean val) { settings.put(pref + key, val); }
    public static void put(String key, float   val) { settings.put(pref + key, val); }
    public static void put(String key, int     val) { settings.put(pref + key, val); }

    public static String  getString(String key) { return settings.getString(pref + key); }
    public static boolean getBool  (String key) { return settings.getBool  (pref + key); }
    public static float   getFloat (String key) { return settings.getFloat (pref + key); }
    public static int     getInt   (String key) { return settings.getInt   (pref + key); }

    public static String  getString(String key, String  def) { return settings.getString(pref + key, def); }
    public static boolean getBool  (String key, boolean def) { return settings.getBool  (pref + key, def); }
    public static float   getFloat (String key, float   def) { return settings.getFloat (pref + key, def); }
    public static int     getInt   (String key, int     def) { return settings.getInt   (pref + key, def); }
}