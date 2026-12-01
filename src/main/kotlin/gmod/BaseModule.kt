package gmod

class BaseModule : IModule {

    override val name = "gmod-kt-base"
    override val moduleVersion = "1.0.0"

    override fun load(lua: ILua, isServerside: Boolean, isMultithreaded: Boolean) {
        println("BaseModule loaded")
    }

    override fun unload(lua: ILua) {
        println("BaseModule unloaded")
    }

}