package services;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.HEAD;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import domains.User;

@Path("/users")
@Consumes(value = MediaType.APPLICATION_JSON)
@Produces(value = MediaType.APPLICATION_JSON)
public class UserService {

	// User database pre-initialization
	private static final List<User> users = new ArrayList<>();

	static {
		users.add(new User(1L, "oscar", "oscar@yahoo.es", "1234"));
		users.add(new User(2L, "juan", "juan@yahoo.es", "1234"));
		users.add(new User(3L, "maria", "maria@yahoo.es", "1234"));
	}

	@GET
	public Response findAllUsers() {
		return Response.ok(this.users).build();
	}

	@POST
	public Response createUser(User userRequest) {
		userRequest.setId(users.size() + 1l);
		this.users.add(userRequest);
		return Response.ok(userRequest).build();
	}

	@PUT
	public Response updateUser(User userRequest) {

		for (int i = 0; i < this.users.size(); i++) {

			if (this.users.get(i).getId().equals(userRequest.getId())) {
				List<User> found = this.users;
				User updateUser = found.get(i);
				updateUser.setPassword(userRequest.getPassword());
				updateUser.setName(userRequest.getName());
				return Response.ok(updateUser).build();
			} 
		}
		return Response.status(Status.BAD_REQUEST).entity("User not found").build();

	}


	@DELETE
	@Path("{userId}")
	public Response deleteUser(@PathParam("userId") long userId) {
		System.out.println("userId ==> " + userId);

		for (int i = 0; i < this.users.size(); i++) {

			if (this.users.get(i).getId().equals(userId)) {
				List<User> found = this.users;
				User updateUser = found.get(i);
				this.users.remove(updateUser);
				return Response.noContent().build();
			}
		}
		return Response.status(Status.BAD_REQUEST).entity("User not found").build();

	}

	@HEAD
	public Response pingUsersService() {
		return Response.noContent().header("running", true).build();
	}

}
